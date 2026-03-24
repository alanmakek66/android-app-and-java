package com.example.translstaff;

import java.util.List;

public interface DataCallback {
    void onDataFetched(List<FqaModel> fqaModels);

    void onDataFetched2(List<TranslateList> translateLists);
}
