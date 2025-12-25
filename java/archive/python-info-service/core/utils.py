from typing import Optional
from urllib.parse import urlencode


def create_url_with_params(base_url: str, query_params: Optional[dict]) -> str:
    """
    Creating a URL with additional parameters

    Args:
        base_url (str): the base URL.
        query_params (dict): a dictionary of query parameters.

    Returns:
        str: The full URL with query parameters.
    """
    if query_params:
        return f"{base_url}?{urlencode(query_params)}"
    return base_url
