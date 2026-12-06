
const StudentTable = ({
    students,
    onEdit,
    onDelete,
    onView,
}) => {
    return (
        <div className="overflow-x-auto rounded-xl border border-gray-200 bg-white shadow-sm">
            <table className="w-full table-fixed text-left text-xs text-gray-600">
                <colgroup>
                    <col className="w-[6%]" />
                    <col className="w-[13%]" />
                    <col className="w-[27%]" />
                    <col className="w-[6%]" />
                    <col className="w-[8%]" />
                    <col className="w-[12%]" />
                    <col className="w-[10%]" />
                    <col className="w-[18%]" />
                </colgroup>

                <thead className="bg-gray-100 text-xs uppercase tracking-wider text-gray-700">
                    <tr>
                        <th className="px-3 py-4">ID</th>
                        <th className="px-3 py-4">Name</th>
                        <th className="px-3 py-4">Email</th>
                        <th className="px-3 py-4">Age</th>
                        <th className="px-3 py-4">Gender</th>
                        <th className="px-3 py-4">Phone</th>
                        <th className="px-3 py-4">City</th>
                        <th className="px-3 py-4">Actions</th>
                    </tr>
                </thead>

                <tbody className="divide-y divide-gray-200">
                    {students.map((student) => (
                        <tr
                            key={student.id}
                            className="transition-colors hover:bg-blue-50"
                        >
                            <td className="px-3 py-4 font-medium text-gray-900">
                                {student.id}
                            </td>

                            <td
                                className="truncate px-3 py-4 font-medium text-gray-900"
                                title={student.studName}
                            >
                                {student.studName}
                            </td>

                            <td
                                className="truncate px-3 py-4"
                                title={student.email}
                            >
                                {student.email}
                            </td>

                            <td className="px-3 py-4">{student.age}</td>

                            <td className="truncate px-3 py-4">
                                {student.gender}
                            </td>

                            <td
                                className="truncate px-3 py-4"
                                title={student.phoneNo}
                            >
                                {student.phoneNo}
                            </td>

                            <td
                                className="truncate px-3 py-4"
                                title={student.studAddressDto?.city}
                            >
                                {student.studAddressDto?.city ?? "—"}
                            </td>

                           <td className="px-2 py-3">
                                <div className="flex flex-wrap items-center gap-1.5">
                                    <button
                                        onClick={() => onView(student)}
                                        className="rounded-md border border-gray-200 bg-white px-2 py-1.5 text-xs font-medium text-gray-700 hover:bg-gray-100"
                                    >
                                        View
                                    </button>

                                    <button
                                        onClick={() => onEdit(student)}
                                        className="rounded-md border border-blue-200 bg-blue-50 px-2 py-1.5 text-xs font-medium text-blue-700 hover:bg-blue-100"
                                    >
                                        Edit
                                    </button>

                                    <button
                                        onClick={() => onDelete(student)}
                                        className="rounded-md border border-red-200 bg-red-50 px-2 py-1.5 text-xs font-medium text-red-700 hover:bg-red-100"
                                    >
                                        Delete
                                    </button>
                                </div>
                            </td>
                        </tr>
                    ))}
                </tbody>
            </table>
        </div>
    );
};

export default StudentTable;
