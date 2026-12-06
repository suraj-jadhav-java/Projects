
function StudentDetails({ student, onClose, onEdit }) {
    if (!student) {
        return null;
    }

    const details = [
        { label: "Student ID", value: student.id },
        { label: "Full Name", value: student.studName },
        { label: "Email", value: student.email },
        { label: "Age", value: student.age },
        { label: "Gender", value: student.gender },
        { label: "Phone Number", value: student.phoneNo },
        { label: "Date of Birth", value: student.dateOfBirth },
        {
            label: "City",
            value: student.studAddressDto?.city,
        },
        {
            label: "Sub-district",
            value: student.studAddressDto?.subDistrict,
        },
        {
            label: "District",
            value: student.studAddressDto?.district,
        },
        {
            label: "State",
            value: student.studAddressDto?.state,
        },
        {
            label: "Country",
            value: student.studAddressDto?.country,
        },
    ];

    return (
        <div className="mb-8 rounded-xl border border-gray-200 bg-white p-6 shadow-sm">
            <div className="mb-6 flex flex-col gap-3 sm:flex-row sm:items-center sm:justify-between">
                <div>   
                    <h2 className="text-xl font-semibold text-gray-900">
                        Student Details
                    </h2>
                    <p className="mt-1 text-sm text-gray-500">
                        Complete information for student #{student.id}
                    </p>
                </div>

                <div className="flex gap-2">
                    <button
                        onClick={onEdit}
                        className="rounded-lg bg-blue-600 px-4 py-2 text-sm font-medium text-white transition hover:bg-blue-700"
                    >
                        Edit Student
                    </button>

                    <button
                        onClick={onClose}
                        className="rounded-lg border border-gray-300 px-4 py-2 text-sm font-medium text-gray-700 transition hover:bg-gray-100"
                    >
                        Close
                    </button>
                </div>
            </div>

            <div className="grid grid-cols-1 gap-4 sm:grid-cols-2 lg:grid-cols-3">
                {details.map((detail) => (
                    <div
                        key={detail.label}
                        className="rounded-lg bg-gray-50 p-4"
                    >
                        <p className="text-xs font-medium uppercase tracking-wide text-gray-500">
                            {detail.label}
                        </p>

                        <p className="mt-2 break-words text-sm font-medium text-gray-900">
                            {detail.value ?? "—"}
                        </p>
                    </div>
                ))}
            </div>
        </div>
    );
}

export default StudentDetails;
