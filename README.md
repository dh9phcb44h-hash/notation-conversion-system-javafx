# Notation Conversion System - JavaFX

## Overview
This project is a JavaFX-based Notation Conversion System developed for the COMP242 Data Structures course.

The system processes mathematical expressions in two modes: **Conventional Notation** and **Custom Notation**. It supports conversion between infix, postfix, and prefix notation. In conventional mode, the system also evaluates mathematical expressions and displays the computed result.

## Main Idea
The project focuses on expression processing using stack-based algorithms.

It supports:

- Infix to Postfix
- Infix to Prefix
- Postfix to Infix
- Postfix to Prefix
- Prefix to Infix
- Prefix to Postfix
- Conventional expression evaluation
- Custom notation conversion using user-defined operands and precedence rules

## Modes

### Conventional Notation Mode
This mode uses normal mathematical expressions with numeric operands and standard operators.

Supported operators:

```text
+  -  *  /  ^

Example:
Infix: 5 + 3 * 2
Postfix: 5 3 2 * +
Prefix: + 5 * 3 2
Evaluation: 11

or

Domain: A B C D
Expression: A + B $ C
Postfix: A B + C $
Prefix: $ + A B C
