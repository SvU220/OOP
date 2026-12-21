package org.skypro.skyshop.product;

import java.util.ArrayList;
import java.util.List;

public class SearchEngine {
    private final List<Searchable> checkElements = new ArrayList<>();

    public void add(Searchable addElement) {
        checkElements.add(addElement);
    }

    public List<Searchable> search(String searchTerm) {
        List<Searchable> results = new ArrayList<>();
        for (Searchable element : checkElements) {
            if (element.nameObject().contains(searchTerm)) {
                results.add(element);
            }
        }
        return results;
    }

    public void searchable(String search) throws BestResultNotFound {
        if (search.isEmpty()) {
            throw new BestResultNotFound("пустой поисковый запрос");
        }
        Searchable best = null;
        int maxCount = 0;
        for (Searchable element : checkElements) {
            String name = element.nameObject();
            int count = 0;
            int index = name.indexOf(search);
            while (index != -1) {
                count++;
                index = name.indexOf(search, index + search.length());
            }
            if (count > maxCount) {
                maxCount = count;
                best = element;
            }
        }
        if (best == null) {
            throw new BestResultNotFound("элемент не найден");
        }
        System.out.println(best);
    }
}
