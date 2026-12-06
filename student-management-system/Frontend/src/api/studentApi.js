import axiosClient from "./axiosClient"

export const getAllStudents = async (
    pageNo = 0,
    size = 5,
    sortBy = "name",
    direction = "asc"
) => {
    const response = await axiosClient.get("/student/get-all", {
        params: {
            pageNo,
            size,
            sortBy,
            direction,
        },
    });

    return response.data;
};


export const getStudentById = async (id) => {
    const response = await axiosClient.get(`/student/get-by-id/${id}`);
    return response.data
};



export const searchStudentsByName = async (
    name,
    pageNo = 0,
    pageSize = 5,
    sortBy = "name",
    direction = "asc"
) => {
    const response = await axiosClient.get(
        "/student/get-by-name",
        {
            params: {
                name,
                pageNo,
                pageSize,
                sortBy,
                direction,
            },
        }
    );

    return response.data;
};


export const createStudent = async(studentData) => {
    const response = await axiosClient.post(
        "student/send-data",
        studentData
    )
    return response.data;
}


export const updateStudent = async (id, studentData) => {
    const response = await axiosClient.put(
        `/student/update-student/${id}`,
        studentData
    );

    return response.data;
};


export const deleteStudent = async (id) => {
    const response = await axiosClient.delete(`/student/${id}`);
    return response.data;
};



export const filterStudentsByGender = async (
    gender,
    pageNo = 0,
    pageSize = 5,
    sortBy = "name",
    direction = "asc"
) => {
    const response = await axiosClient.get(
        "/student/get-matching-gender",
        {
            params: {
                gender,
                pageNo,
                pageSize,
                sortBy,
                direction,
            },
        }
    );

    return response.data;
};



export const filterStudentsByCity = async (
    city,
    pageNo = 0,
    pageSize = 5
) => {
    const response = await axiosClient.get(
        "/student/get-by-city",
        {
            params: {
                city,
                pageNo,
                pageSize,
            },
        }
    );

    return response.data;
};



export const filterStudentsByAge = async (
    age,
    pageNo = 0,
    pageSize = 5
) => {
    const response = await axiosClient.get(
        `/student/get-age-greater-than/${age}`,
        {
            params: {
                pageNo,
                pageSize,
            },
        }
    );

    return response.data;
};



export const filterStudentsByDob = async (
    date,
    pageNo = 0,
    pageSize = 5
) => {
    const response = await axiosClient.get(
        "/student/get-by-dob",
        {
            params: {
                date,
                pageNo,
                pageSize,
            },
        }
    );

    return response.data;
};
