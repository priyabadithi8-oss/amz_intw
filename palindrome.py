def is_palindrome(text: str) -> bool:
    """Return True if the given text is a palindrome.

    The check ignores spaces, punctuation, and case.
    """
    print("Checking if the text is a palindrome...")
    cleaned = ''.join(ch.lower() for ch in text if ch.isalnum())
    return cleaned == cleaned[::-1]




def main() -> None:
    user_input = input("Enter a number to check for palindrome: ")

    if not user_input.strip().lstrip('+-').isdigit():
        print("Please enter a number, not text.")
        return

    if is_palindrome(user_input):
        print(f'"{user_input}" is a palindrome.')
    else:
        print(f'"{user_input}" is not a palindrome.')


if __name__ == '__main__':
    main()
