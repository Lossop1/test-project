#!/usr/bin/env python3
"""
A simple example Python script for the test-project repository.
This demonstrates basic project structure.
"""

def greet(name="World"):
    """
    Greet someone by name.
    
    Args:
        name (str): The name to greet. Defaults to "World".
    
    Returns:
        str: A greeting message.
    """
    return f"Hello, {name}!"


def main():
    """Main function to run the example."""
    print(greet())
    print(greet("Test Project"))


if __name__ == "__main__":
    main()
