package pe.resteban.core.response;

import java.util.List;

public class PagedResponse<T> extends ApiResponse<List<T>> {

    private final int page;
    private final int size;
    private final long totalElements;
    private final int totalPages;

    private PagedResponse(List<T> content, int page, int size, long totalElements) {
        super(true, "OK", content);
        this.page = page;
        this.size = size;
        this.totalElements = totalElements;
        this.totalPages = size == 0 ? 0 : (int) Math.ceil((double) totalElements / size);
    }

    public static <T> PagedResponse<T> of(List<T> content, int page, int size, long totalElements) {
        return new PagedResponse<>(content, page, size, totalElements);
    }

    public int getPage() { return page; }
    public int getSize() { return size; }
    public long getTotalElements() { return totalElements; }
    public int getTotalPages() { return totalPages; }
}
