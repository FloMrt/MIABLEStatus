package org.apache.olingo.odata2.core.servicedocument;

import java.util.List;
import org.apache.olingo.odata2.api.servicedocument.Categories;
import org.apache.olingo.odata2.api.servicedocument.Category;
import org.apache.olingo.odata2.api.servicedocument.Fixed;

/* JADX INFO: loaded from: classes5.dex */
public class CategoriesImpl implements Categories {
    private List<Category> categoryList;
    private Fixed fixed;
    private String href;
    private String scheme;

    @Override // org.apache.olingo.odata2.api.servicedocument.Categories
    public String getHref() {
        return this.href;
    }

    @Override // org.apache.olingo.odata2.api.servicedocument.Categories
    public Fixed getFixed() {
        return this.fixed;
    }

    @Override // org.apache.olingo.odata2.api.servicedocument.Categories
    public String getScheme() {
        return this.scheme;
    }

    @Override // org.apache.olingo.odata2.api.servicedocument.Categories
    public List<Category> getCategoryList() {
        return this.categoryList;
    }

    public CategoriesImpl setHref(String str) {
        this.href = str;
        return this;
    }

    public CategoriesImpl setFixed(Fixed fixed) {
        this.fixed = fixed;
        return this;
    }

    public CategoriesImpl setScheme(String str) {
        this.scheme = str;
        return this;
    }

    public CategoriesImpl setCategoryList(List<Category> list) {
        this.categoryList = list;
        return this;
    }
}
