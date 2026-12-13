// SPDX-License-Identifier: MIT
pragma solidity ^0.8.0;

contract Bank {

    uint public balance;

    // Deposit amount
    function deposit(uint amount) public {
        balance = balance + amount;
    }

    // Withdraw amount
    function withdraw(uint amount) public {
        require(amount <= balance, "Insufficient Balance");

        balance = balance - amount;
    }

    // Display balance
    function showBalance() public view returns (uint) {
        return balance;
    }
}
