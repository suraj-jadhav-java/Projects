
import { useEffect, useState } from "react";
import {
    getAllStudents,
    getStudentById,
    searchStudentsByName,
    createStudent,
    updateStudent,
    deleteStudent,
    filterStudentsByGender,
    filterStudentsByCity,
    filterStudentsByAge,
    filterStudentsByDob,
} from "../api/studentApi";

import StudentTable from "../components/StudentTable";
import Pagination from "../components/Pagination";
import StudentForm from "../components/StudentForm";
import StudentDetails from "../components/StudentDetails";
import Modal from "../components/Modal";

function StudentsPage() {
    const [students, setStudents] = useState([]);
    const [pageNo, setPageNo] = useState(0);
    const [pageSize] = useState(5);
    const [totalPages, setTotalPages] = useState(0);
    const [totalElements, setTotalElements] = useState(0);

    const [searchName, setSearchName] = useState("");

    const [showForm, setShowForm] = useState(false);
    const [editingStudent, setEditingStudent] = useState(null);
    const [submitting, setSubmitting] = useState(false);

    const [message, setMessage] = useState("");
    const [messageType, setMessageType] = useState("");
    const [retryCount, setRetryCount] = useState(0);

    const [loading, setLoading] = useState(true);
    const [error, setError] = useState("");

    const [viewingStudent, setViewingStudent] = useState(null);

    const [sortBy, setSortBy] = useState("name");
    const [direction, setDirection] = useState("asc");

    const [filterType, setFilterType] = useState("name");
    const [filterValue, setFilterValue] = useState("");

    const [appliedFilter, setAppliedFilter] = useState({
        type: "",
        value: "",
    });

    useEffect(() => {
        const fetchStudents = async () => {
            try {
                setLoading(true);
                setError("");

                let data;

            if (appliedFilter.type === "name") {
                data = await searchStudentsByName(
                    appliedFilter.value, pageNo, pageSize, sortBy, direction
                );
            } else if (appliedFilter.type === "gender") {
                data = await filterStudentsByGender(
                    appliedFilter.value, pageNo, pageSize, sortBy, direction
                );
            } else if (appliedFilter.type === "city") {
                data = await filterStudentsByCity(
                    appliedFilter.value, pageNo, pageSize
                );
            } else if (appliedFilter.type === "age") {
                data = await filterStudentsByAge(
                    appliedFilter.value, pageNo, pageSize
                );
            } else if (appliedFilter.type === "dob") {
                data = await filterStudentsByDob(
                    appliedFilter.value, pageNo, pageSize
                );
            } else {
                data = await getAllStudents(
                    pageNo, pageSize, sortBy, direction
                );
            }

                setStudents(data.content);
                setTotalPages(data.totalPages);
                setTotalElements(data.totalElements);
            } catch (err) {
                setError("Failed to fetch students.");
                console.error(err);
            } finally {
                setLoading(false);
            }
        };

        fetchStudents();
    }, [
        pageNo,
        pageSize,
        retryCount,
        sortBy,
        direction,
        appliedFilter
    ]);

    // const handleSearch = (event) => {
    //     event.preventDefault();
    //     setPageNo(0);
    //     setSearchName(searchInput.trim());
    //     setSelectedGender("");
    //     setSelectedCity("");
    //     setCityInput("");
    //     setSelectedAge("");
    //     setAgeInput("");
    //     setSelectedDob("");
    //     setDobInput("");
    // };

    // const handleClearSearch = () => {
    //     setSearchInput("");
    //     setSearchName("");
    //     setSelectedGender("");
    //     setPageNo(0);
    // };

    const handleSaveStudent = async (studentData) => {
        try {
            setSubmitting(true);
            setMessage("");
            setMessageType("");

            if (editingStudent) {
                await updateStudent(editingStudent.id, studentData);
                setMessage("Student updated successfully!");
            } else {
                await createStudent(studentData);
                setMessage("Student created successfully!");
            }

            setMessageType("success");
            setShowForm(false);
            setEditingStudent(null);

            //setSearchInput("");
            setSearchName("");
            setPageNo(0);

            // Refresh the list even if pageNo is already 0.
            setRetryCount((count) => count + 1);
        } catch (err) {
            console.error(err);

            const responseMessage = err.response?.data?.message;

            setMessage(
                responseMessage ||
                    `Failed to ${editingStudent ? "update" : "create"} student. Please check the details.`
            );
            setMessageType("error");
        } finally {
            setSubmitting(false);
        }
    };

    const handleAddStudent = () => {
        setEditingStudent(null);
        setShowForm((current) => !current);
        setMessage("");
        setMessageType("");
    };

    const handleEditStudent = (student) => {
        setEditingStudent(student);
        setShowForm(true);
        setMessage("");
        setMessageType("");
    };

    const handleCancelForm = () => {
        setShowForm(false);
        setEditingStudent(null);
    };

    const handleDeleteStudent = async (student) => {
        const confirmed = window.confirm(
            `Are you sure you want to delete ${student.studName}?`
        );

        if (!confirmed) {
            return;
        }

        try {
            setMessage("");
            setMessageType("");

            await deleteStudent(student.id);

            setMessage("Student deleted successfully!");
            setMessageType("success");

            // If the current page becomes empty, go to the previous page.
            if (students.length === 1 && pageNo > 0) {
                setPageNo((currentPage) => currentPage - 1);
            } else {
                setRetryCount((count) => count + 1);
            }
        } catch (err) {
            console.error(err);

            setMessage(
                err.response?.data?.message ||
                    "Failed to delete student. Please try again."
            );
            setMessageType("error");
        }
    };


    const handleViewStudent = async (student) => {
        try {
            setMessage("");
            setMessageType("");

            const data = await getStudentById(student.id);
            setViewingStudent(data);
        } catch (err) {
            console.error(err);

            setMessage(
                err.response?.data?.message ||
                    "Failed to load student details."
            );
            setMessageType("error");
        }
    };


    if (loading) {
        return (
            <p className="p-8 text-gray-600">
                Loading students...
            </p>
        );
    }

    if (error) {
        return (
            <div className="flex min-h-[60vh] flex-col items-center justify-center p-8 text-center">
                <h2 className="text-xl font-semibold text-gray-800">
                    Unable to load students
                </h2>

                <p className="mt-2 text-sm text-gray-600">
                    {error}
                </p>

                <div className="mt-5 flex flex-wrap justify-center gap-3">
                    <button
                        onClick={() => setRetryCount((count) => count + 1)}
                        className="rounded-lg border border-gray-300 px-4 py-2 text-sm hover:bg-gray-100"
                    >
                        Try again
                    </button>

                    <button
                        onClick={() => {
                            setEditingStudent(null);
                            setShowForm(true);
                            setMessage("");
                            setMessageType("");
                        }}
                        className="rounded-lg bg-blue-600 px-4 py-2 text-sm font-medium text-white hover:bg-blue-700"
                    >
                        Add Student
                    </button>
                </div>
            </div>
        );
    }


    return (
        <main className="min-h-screen bg-gray-50 p-6 md:p-10">
            <div className="mx-auto max-w-7xl">
                <div className="mb-6 flex flex-col gap-4 sm:flex-row sm:items-center sm:justify-between">
                    <h1 className="text-3xl font-bold text-gray-900">
                        Students
                    </h1>

                    <button
                        onClick={handleAddStudent}
                        className="inline-flex items-center justify-center gap-2 rounded-lg bg-blue-600 px-5 py-3 text-sm font-medium text-white transition hover:bg-blue-700"
                    >
                        {showForm && !editingStudent
                            ? "Close Form"
                            : "+ Add Student"}
                    </button>
                </div>

                {message && (
                    <div
                        role="status"
                        className={`mb-5 rounded-lg border p-3 text-sm ${
                            messageType === "success"
                                ? "border-green-200 bg-green-50 text-green-700"
                                : "border-red-200 bg-red-50 text-red-700"
                        }`}
                    >
                        {message}
                    </div>
                )}

                
                {showForm && (
                    <Modal
                        title={editingStudent ? "Edit Student" : "Add Student"}
                        onClose={handleCancelForm}
                    >
                        <StudentForm
                            initialData={editingStudent}
                            onSubmit={handleSaveStudent}
                            onCancel={handleCancelForm}
                            submitting={submitting}
                        />
                    </Modal>
                )}


                
                {viewingStudent && (
                    <Modal
                        title="Student Details"
                        onClose={() => setViewingStudent(null)}
                    >
                        <StudentDetails
                            student={viewingStudent}
                            onClose={() => setViewingStudent(null)}
                            onEdit={() => {
                                setEditingStudent(viewingStudent);
                                setViewingStudent(null);
                                setShowForm(true);
                                setMessage("");
                                setMessageType("");
                            }}
                        />
                    </Modal>
                )}



                {/* <form
                    onSubmit={handleSearch}
                    className="mb-6 flex flex-col gap-3 sm:flex-row"
                >
                    <input
                        type="text"
                        value={searchInput}
                        onChange={(event) =>
                            setSearchInput(event.target.value)
                        }
                        placeholder="Search students by name..."
                        className="min-w-0 flex-1 rounded-lg border border-gray-300 bg-white px-4 py-3 text-sm outline-none transition focus:border-blue-500 focus:ring-2 focus:ring-blue-100"
                    />

                    <button
                        type="submit"
                        className="rounded-lg bg-blue-600 px-6 py-3 text-sm font-medium text-white transition hover:bg-blue-700"
                    >
                        Search
                    </button>

                    {searchName && (
                        <button
                            type="button"
                            onClick={handleClearSearch}
                            className="rounded-lg border border-gray-300 bg-white px-5 py-3 text-sm font-medium text-gray-700 transition hover:bg-gray-100"
                        >
                            Clear
                        </button>
                    )}
                </form>
                
                {!searchName && (
                    <form
                        onSubmit={(event) => {
                            event.preventDefault();
                            setPageNo(0);
                            setSelectedGender("");
                            setSelectedCity(cityInput.trim());
                            setSelectedAge("");
                            setAgeInput("");
                            setSelectedDob("");
                            setDobInput("");
                        }}
                        className="mb-6 flex flex-col gap-3 sm:flex-row"
                    >
                        <input
                            type="text"
                            value={cityInput}
                            onChange={(event) => setCityInput(event.target.value)}
                            placeholder="Filter by city..."
                            className="w-full rounded-lg border border-gray-300 bg-white px-4 py-2.5 text-sm outline-none focus:border-blue-500 sm:max-w-sm"
                        />

                        <button
                            type="submit"
                            className="rounded-lg bg-blue-600 px-5 py-2.5 text-sm font-medium text-white hover:bg-blue-700"
                        >
                            Filter City
                        </button>

                        {selectedCity && (
                            <button
                                type="button"
                                onClick={() => {
                                    setCityInput("");
                                    setSelectedCity("");
                                    setPageNo(0);
                                }}
                                className="rounded-lg border border-gray-300 px-5 py-2.5 text-sm font-medium text-gray-700 hover:bg-gray-100"
                            >
                                Clear City
                            </button>
                        )}
                    </form>
                )}

                
                {!searchName && (
                    <form
                        onSubmit={(event) => {
                            event.preventDefault();

                            if (ageInput.trim() === "") {
                                return;
                            }

                            const age = Number(ageInput);

                            if (!Number.isInteger(age) || age < 0) {
                                return;
                            }

                            setPageNo(0);
                            setSelectedGender("");
                            setSelectedCity("");
                            setCityInput("");
                            setSelectedAge(String(age));
                            setSelectedDob("");
                            setDobInput("");
                        }}
                        className="mb-6 flex flex-col gap-3 sm:flex-row sm:items-center"
                    >
                        <input
                            type="number"
                            min="0"
                            step="1"
                            value={ageInput}
                            onChange={(event) => setAgeInput(event.target.value)}
                            placeholder="Enter minimum age..."
                            className="w-full rounded-lg border border-gray-300 bg-white px-4 py-2.5 text-sm outline-none focus:border-blue-500 sm:max-w-sm"
                        />

                        <button
                            type="submit"
                            className="rounded-lg bg-blue-600 px-5 py-2.5 text-sm font-medium text-white hover:bg-blue-700"
                        >
                            Filter Age
                        </button>

                        {selectedAge !== "" && (
                            <button
                                type="button"
                                onClick={() => {
                                    setAgeInput("");
                                    setSelectedAge("");
                                    setPageNo(0);
                                }}
                                className="rounded-lg border border-gray-300 px-5 py-2.5 text-sm font-medium text-gray-700 hover:bg-gray-100"
                            >
                                Clear Age
                            </button>
                        )}
                    </form>
                )}

                
                {!searchName && (
                    <form
                        onSubmit={(event) => {
                            event.preventDefault();

                            if (!dobInput) {
                                return;
                            }

                            setPageNo(0);
                            setSelectedGender("");
                            setSelectedCity("");
                            setCityInput("");
                            setSelectedAge("");
                            setAgeInput("");
                            setSelectedDob(dobInput);
                        }}
                        className="mb-6 flex flex-col gap-3 sm:flex-row sm:items-center"
                    >
                        <input
                            type="date"
                            value={dobInput}
                            onChange={(event) => setDobInput(event.target.value)}
                            className="rounded-lg border border-gray-300 bg-white px-4 py-2.5 text-sm outline-none focus:border-blue-500"
                        />

                        <button
                            type="submit"
                            className="rounded-lg bg-blue-600 px-5 py-2.5 text-sm font-medium text-white hover:bg-blue-700"
                        >
                            Filter DOB
                        </button>

                        {selectedDob && (
                            <button
                                type="button"
                                onClick={() => {
                                    setDobInput("");
                                    setSelectedDob("");
                                    setPageNo(0);
                                }}
                                className="rounded-lg border border-gray-300 px-5 py-2.5 text-sm font-medium text-gray-700 hover:bg-gray-100"
                            >
                                Clear DOB
                            </button>
                        )}
                    </form>
                )} */}
                
                
                <form
                    className="mb-6 border-b border-gray-200 pb-4"
                    onSubmit={(event) => {
                        event.preventDefault();

                        const value = filterValue.trim();

                        if (!value) {
                            setMessage("Please enter or select a filter value.");
                            setMessageType("error");
                            return;
                        }

                        if (
                            filterType === "age" &&
                            (!Number.isInteger(Number(value)) || Number(value) < 0)
                        ) {
                            setMessage("Please enter a valid age.");
                            setMessageType("error");
                            return;
                        }

                        setMessage("");
                        setMessageType("");
                        setPageNo(0);

                        setAppliedFilter({
                            type: filterType,
                            value: value,
                        });
                    }}
                >
                    <div className="flex flex-wrap items-center gap-3">
                        <label
                            htmlFor="filterType"
                            className="text-sm font-medium text-gray-700"
                        >
                            Filter by
                        </label>

                        <select
                            id="filterType"
                            value={filterType}
                            onChange={(event) => {
                                setFilterType(event.target.value);
                                setFilterValue("");
                            }}
                            className="rounded-lg border border-gray-300 bg-white px-3 py-2 text-sm"
                        >
                            <option value="name">Student Name</option>
                            <option value="gender">Gender</option>
                            <option value="city">City</option>
                            <option value="age">Age Greater Than</option>
                            <option value="dob">Date of Birth</option>
                        </select>

                        {filterType === "gender" ? (
                            <select
                                value={filterValue}
                                onChange={(event) => setFilterValue(event.target.value)}
                                className="rounded-lg border border-gray-300 bg-white px-3 py-2 text-sm"
                            >
                                <option value="">Select gender</option>
                                <option value="MALE">Male</option>
                                <option value="FEMALE">Female</option>
                                <option value="OTHER">Other</option>
                            </select>
                        ) : (
                            <input
                                type={
                                    filterType === "age"
                                        ? "number"
                                        : filterType === "dob"
                                        ? "date"
                                        : "text"
                                }
                                min={filterType === "age" ? "0" : undefined}
                                step={filterType === "age" ? "1" : undefined}
                                value={filterValue}
                                onChange={(event) => setFilterValue(event.target.value)}
                                placeholder={
                                    filterType === "name"
                                        ? "Enter student name..."
                                        : filterType === "city"
                                        ? "Enter city..."
                                        : filterType === "age"
                                            ? "Enter age..."
                                            : undefined
                                }
                                className="min-w-0 rounded-lg border border-gray-300 bg-white px-3 py-2 text-sm sm:w-48"
                            />
                        )}

                        <button
                            type="button"
                            onClick={() => {
                                const value = filterValue.trim();

                                if (!value) {
                                    setMessage("Please enter or select a filter value.");
                                    setMessageType("error");
                                    return;
                                }

                                if (
                                    filterType === "age" &&
                                    (!Number.isInteger(Number(value)) || Number(value) < 0)
                                ) {
                                    setMessage("Please enter a valid age.");
                                    setMessageType("error");
                                    return;
                                }

                                setMessage("");
                                setMessageType("");
                                setPageNo(0);

                                setAppliedFilter({
                                    type: filterType,
                                    value: value,
                                });
                            }}
                            className="rounded-lg bg-blue-600 px-4 py-2 text-sm font-medium text-white hover:bg-blue-700"
                        >
                            Apply
                        </button>

                        {appliedFilter.type !== "" && (
                            <button
                                type="button"
                                onClick={() => {
                                    setFilterType("name");
                                    setFilterValue("");
                                    setAppliedFilter({
                                        type: "",
                                        value: "",
                                    });

                                    setPageNo(0);
                                    setMessage("");
                                    setMessageType("");
                                }}
                                className="rounded-lg border border-gray-300 px-4 py-2 text-sm font-medium text-gray-700 hover:bg-gray-50"
                                >
                                Clear
                            </button>
                        )}
                    </div>
                </form>


                
                <div className="mb-6 flex flex-col gap-3 sm:flex-row sm:items-center">
                    <label className="flex items-center gap-2 text-sm font-medium text-gray-700">
                        Sort by
                        <select
                            value={sortBy}
                            onChange={(event) => {
                                setSortBy(event.target.value);
                                setPageNo(0);
                            }}
                            className="rounded-lg border border-gray-300 bg-white px-3 py-2.5 outline-none focus:border-blue-500"
                        >
                            <option value="name">Name</option>
                            <option value="age">Age</option>
                        </select>
                    </label>

                    <label className="flex items-center gap-2 text-sm font-medium text-gray-700">
                        Order
                        <select
                            value={direction}
                            onChange={(event) => {
                                setDirection(event.target.value);
                                setPageNo(0);
                            }}
                            className="rounded-lg border border-gray-300 bg-white px-3 py-2.5 outline-none focus:border-blue-500"
                        >
                            <option value="asc">Ascending</option>
                            <option value="desc">Descending</option>
                        </select>
                    </label>
                </div>


                {students.length === 0 ? (
                    <div className="rounded-xl border border-gray-200 bg-white p-8 text-center">
                        <div className="mx-auto flex h-14 w-14 items-center justify-center rounded-full bg-blue-50">
                            <span className="text-2xl text-blue-600">+</span>
                        </div>

                        <h2 className="mt-4 text-lg font-semibold text-gray-800">
                            {appliedFilter.type
                                ? "No matching students"
                                : "No students yet"}
                        </h2>

                        <p className="mt-2 text-sm text-gray-500">
                            {appliedFilter.type
                                ? "No students match your selected filter. Try changing or clearing it."
                                : "Get started by adding your first student to the system."}
                        </p>

                        {!appliedFilter.type && (
                            <button
                                type="button"
                                onClick={() => {
                                    setEditingStudent(null);
                                    setShowForm(true);
                                    setMessage("");
                                    setMessageType("");
                                }}
                                className="mt-5 rounded-lg bg-blue-600 px-5 py-2.5 text-sm font-medium text-white hover:bg-blue-700"
                            >
                                + Add Student
                            </button>
                        )}

                        {appliedFilter.type && (
                            <button
                                type="button"
                                onClick={() => {
                                    setFilterType("name");
                                    setFilterValue("");
                                    setAppliedFilter({ type: "", value: "" });
                                    setPageNo(0);
                                    setMessage("");
                                    setMessageType("");
                                }}
                                className="mt-5 rounded-lg border border-gray-300 px-5 py-2.5 text-sm font-medium text-gray-700 hover:bg-gray-50"
                            >
                                Clear Filter
                            </button>
                        )}
                    </div>
                ) : (
                    <StudentTable
                        students={students}
                        onEdit={handleEditStudent}
                        onDelete={handleDeleteStudent}
                        onView={handleViewStudent}
                    />
                )}


                <div className="mt-4 text-sm text-gray-600">
                    {searchName
                        ? `Matching students: ${totalElements} for "${searchName}"`
                        : `Total students: ${totalElements}`}
                </div>

                <Pagination
                    pageNo={pageNo}
                    totalPages={totalPages}
                    onPageChange={setPageNo}
                />
            </div>
        </main>
    );
}

export default StudentsPage;
