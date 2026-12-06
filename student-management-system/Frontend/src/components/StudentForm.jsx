
import { useEffect, useState } from "react";

const createEmptyForm = () => ({
    studName: "",
    email: "",
    age: "",
    phoneNo: "",
    dateOfBirth: "",
    gender: "",
    studAddressDto: {
        city: "",
        subDistrict: "",
        district: "",
        state: "",
        country: "",
    },
});

function StudentForm({
    initialData,
    onSubmit,
    onCancel,
    submitting,
}) {
    const [formData, setFormData] = useState(createEmptyForm);

    useEffect(() => {
        if (initialData) {
            setFormData({
                studName: initialData.studName ?? "",
                email: initialData.email ?? "",
                age: initialData.age ?? "",
                phoneNo: initialData.phoneNo ?? "",
                dateOfBirth: initialData.dateOfBirth ?? "",
                gender: initialData.gender ?? "",
                studAddressDto: {
                    city: initialData.studAddressDto?.city ?? "",
                    subDistrict:
                        initialData.studAddressDto?.subDistrict ?? "",
                    district: initialData.studAddressDto?.district ?? "",
                    state: initialData.studAddressDto?.state ?? "",
                    country: initialData.studAddressDto?.country ?? "",
                },
            });
        } else {
            setFormData(createEmptyForm());
        }
    }, [initialData]);

    const handleChange = (event) => {
        const { name, value } = event.target;

        if (name in formData.studAddressDto) {
            setFormData((previous) => ({
                ...previous,
                studAddressDto: {
                    ...previous.studAddressDto,
                    [name]: value,
                },
            }));
        } else {
            setFormData((previous) => ({
                ...previous,
                [name]: value,
            }));
        }
    };

    const handleSubmit = (event) => {
        event.preventDefault();

        onSubmit({
            ...formData,
            age: Number(formData.age),
        });
    };

    const inputClass =
        "w-full rounded-lg border border-gray-300 bg-white px-3 py-2.5 text-sm outline-none transition focus:border-blue-500 focus:ring-2 focus:ring-blue-100";

    const renderInput = (label, name, type = "text", required = true) => (
        <label key={name} className="flex flex-col gap-1.5">
            <span className="text-sm font-medium text-gray-700">
                {label}
            </span>
            <input
                type={type}
                name={name}
                value={
                    name in formData.studAddressDto
                        ? formData.studAddressDto[name]
                        : formData[name]
                }
                onChange={handleChange}
                required={required}
                className={inputClass}
            />
        </label>
    );

    return (
        <form
            onSubmit={handleSubmit}
            className="rounded-xl border border-gray-200 bg-white p-6 shadow-sm"
        >
            <h2 className="mb-6 text-xl font-semibold text-gray-900">
                {initialData ? "Edit Student" : "Add New Student"}
            </h2>

            <div className="grid grid-cols-1 gap-5 sm:grid-cols-2 lg:grid-cols-3">
                {renderInput("Full Name", "studName")}
                {renderInput("Email", "email", "email")}
                {renderInput("Age", "age", "number")}
                {renderInput("Phone Number", "phoneNo", "tel")}
                {renderInput("Date of Birth", "dateOfBirth", "date")}

                <label className="flex flex-col gap-1.5">
                    <span className="text-sm font-medium text-gray-700">
                        Gender
                    </span>
                    <select
                        name="gender"
                        value={formData.gender}
                        onChange={handleChange}
                        required
                        className={inputClass}
                    >
                        <option value="">Select gender</option>
                        <option value="MALE">Male</option>
                        <option value="FEMALE">Female</option>
                        <option value="OTHER">Other</option>
                    </select>
                </label>

                {renderInput("City", "city")}
                {renderInput("Sub-district", "subDistrict")}
                {renderInput("District", "district")}
                {renderInput("State", "state")}
                {renderInput("Country", "country")}
            </div>

            <div className="mt-6 flex justify-end gap-3">
                <button
                    type="button"
                    onClick={onCancel}
                    disabled={submitting}
                    className="rounded-lg border border-gray-300 px-5 py-2.5 text-sm font-medium text-gray-700 transition hover:bg-gray-100 disabled:opacity-50"
                >
                    Cancel
                </button>

                <button
                    type="submit"
                    disabled={submitting}
                    className="rounded-lg bg-blue-600 px-5 py-2.5 text-sm font-medium text-white transition hover:bg-blue-700 disabled:cursor-not-allowed disabled:opacity-50"
                >
                    {submitting
                        ? "Saving..."
                        : initialData
                          ? "Update Student"
                          : "Save Student"}
                </button>
            </div>
        </form>
    );
}

export default StudentForm;
