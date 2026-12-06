
const Pagination = ({ pageNo, totalPages, onPageChange }) => {
    if (totalPages <= 1) {
        return null;
    }

    const getPageNumbers = () => {
        if (totalPages <= 5) {
            return Array.from({ length: totalPages }, (_, index) => index);
        }

        if (pageNo <= 2) {
            return [0, 1, 2, "...", totalPages - 1];
        }

        if (pageNo >= totalPages - 3) {
            return [0, "...", totalPages - 3, totalPages - 2, totalPages - 1];
        }

        return [0, "...", pageNo - 1, pageNo, pageNo + 1, "...", totalPages - 1];
    };

    return (
        <div className="mt-8 flex flex-col items-center gap-4">
            <p className="text-sm text-gray-600">
                Page {pageNo + 1} of {totalPages}
            </p>

            <div className="flex flex-wrap items-center justify-center gap-2">
                <button
                    onClick={() => onPageChange(pageNo - 1)}
                    disabled={pageNo === 0}
                    className="rounded-lg border border-gray-300 bg-white px-4 py-2 text-sm font-medium text-gray-700 transition hover:bg-gray-100 disabled:cursor-not-allowed disabled:opacity-40"
                >
                    Previous
                </button>

                {getPageNumbers().map((page, index) =>
                    page === "..." ? (
                        <span
                            key={`ellipsis-${index}`}
                            className="px-1 text-gray-500"
                        >
                            ...
                        </span>
                    ) : (
                        <button
                            key={page}
                            onClick={() => onPageChange(page)}
                            className={`rounded-lg px-3 py-2 text-sm font-medium transition ${
                                pageNo === page
                                    ? "bg-blue-600 text-white"
                                    : "border border-gray-300 bg-white text-gray-700 hover:bg-gray-100"
                            }`}
                        >
                            {page + 1}
                        </button>
                    )
                )}

                <button
                    onClick={() => onPageChange(pageNo + 1)}
                    disabled={pageNo === totalPages - 1}
                    className="rounded-lg border border-gray-300 bg-white px-4 py-2 text-sm font-medium text-gray-700 transition hover:bg-gray-100 disabled:cursor-not-allowed disabled:opacity-40"
                >
                    Next
                </button>
            </div>
        </div>
    );
};

export default Pagination;
