// SPDX-License-Identifier: MIT
pragma solidity ^0.8.0;

contract Student {

    // Structure to store student details
    struct StudentData {
        uint rollNo;
        string name;
        uint marks;
    }

    // Array of students
    StudentData[] public students;

    // Add student details
    function addStudent(
        uint _rollNo,
        string memory _name,
        uint _marks
    ) public {

        students.push(StudentData(_rollNo, _name, _marks));
    }

    // Display student details
    function getStudent(uint index)
        public
        view
        returns (uint, string memory, uint)
    {
        StudentData memory s = students[index];

        return (s.rollNo, s.name, s.marks);
    }

    // Display total students
    function getTotalStudents() public view returns (uint) {
        return students.length;
    }

    // Fallback function
    fallback() external payable {
    }

    // Receive function
    receive() external payable {
    }
}
