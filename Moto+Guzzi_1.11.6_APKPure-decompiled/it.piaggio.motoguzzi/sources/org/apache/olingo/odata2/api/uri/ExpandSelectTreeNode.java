package org.apache.olingo.odata2.api.uri;

import java.util.List;
import java.util.Map;
import org.apache.olingo.odata2.api.edm.EdmEntitySet;
import org.apache.olingo.odata2.api.edm.EdmException;
import org.apache.olingo.odata2.api.edm.EdmProperty;
import org.apache.olingo.odata2.api.rt.RuntimeDelegate;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ExpandSelectTreeNode {
    public abstract Map<String, ExpandSelectTreeNode> getLinks();

    public abstract List<EdmProperty> getProperties();

    public abstract boolean isAll();

    public static ExpandSelectTreeNodeBuilder entitySet(EdmEntitySet edmEntitySet) {
        return ExpandSelectTreeNodeBuilder.newInstance().entitySet(edmEntitySet);
    }

    public static abstract class ExpandSelectTreeNodeBuilder {
        public abstract ExpandSelectTreeNode build() throws EdmException;

        public abstract ExpandSelectTreeNodeBuilder customExpandedLink(String str, ExpandSelectTreeNode expandSelectTreeNode);

        public abstract ExpandSelectTreeNodeBuilder entitySet(EdmEntitySet edmEntitySet);

        public abstract ExpandSelectTreeNodeBuilder expandedLinks(List<String> list);

        public abstract ExpandSelectTreeNodeBuilder selectedLinks(List<String> list);

        public abstract ExpandSelectTreeNodeBuilder selectedProperties(List<String> list);

        /* JADX INFO: Access modifiers changed from: private */
        public static ExpandSelectTreeNodeBuilder newInstance() {
            return RuntimeDelegate.createExpandSelectTreeNodeBuilder();
        }
    }
}
