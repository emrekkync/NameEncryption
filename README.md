# Name Encryption

A Java console application that encrypts a text by shifting each lowercase English character to the left in the alphabet.

## About

The program asks the user to enter a text and the number of characters to shift left. It finds each character in the alphabet and replaces it with the character located `n` positions to its left.

When the shift passes before `a`, the program continues from `z`.



<img width="643" height="49" alt="alphabet" src="https://github.com/user-attachments/assets/c11133b5-8b41-42b1-923d-e0d8ceb1d455" />


## Invalid Input

The program does not accept uppercase letters, spaces, numbers, or symbols.

The following inputs are invalid:

..Terminal..
Emre
emre1
emre!

## Input Rules

The text must contain only lowercase English letters from `a` to `z`.

If the text contains a space, uppercase letter, number, or symbol, the program displays a warning message and does not perform encryption.

## Example

For a shift value of `4`:

| Original Character | Encrypted Character |
| ------------------ | ------------------- |
| a                  | w                   |
| b                  | x                   |
| c                  | y                   |
| d                  | z                   |
| e                  | a                   |
| f                  | b                   |

..Terminal..
Enter your text: emre
How many characters will be shifted left: 4
Encrypted version of emre is:
aina
