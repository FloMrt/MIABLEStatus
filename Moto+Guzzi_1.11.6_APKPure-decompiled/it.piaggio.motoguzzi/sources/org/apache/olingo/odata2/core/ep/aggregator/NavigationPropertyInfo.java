package org.apache.olingo.odata2.core.ep.aggregator;

import org.apache.olingo.odata2.api.edm.EdmException;
import org.apache.olingo.odata2.api.edm.EdmMultiplicity;
import org.apache.olingo.odata2.api.edm.EdmNavigationProperty;

/* JADX INFO: loaded from: classes5.dex */
public final class NavigationPropertyInfo {
    private EdmMultiplicity multiplicity;
    private String name;

    static NavigationPropertyInfo create(EdmNavigationProperty edmNavigationProperty) throws EdmException {
        NavigationPropertyInfo navigationPropertyInfo = new NavigationPropertyInfo();
        navigationPropertyInfo.name = edmNavigationProperty.getName();
        navigationPropertyInfo.multiplicity = edmNavigationProperty.getMultiplicity();
        return navigationPropertyInfo;
    }

    public String toString() {
        return this.name + "; multiplicity=" + this.multiplicity;
    }

    public EdmMultiplicity getMultiplicity() {
        return this.multiplicity;
    }

    public String getName() {
        return this.name;
    }
}
