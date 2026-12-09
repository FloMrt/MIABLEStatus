package org.apache.olingo.odata2.core.uri;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.olingo.odata2.api.edm.EdmException;
import org.apache.olingo.odata2.api.uri.ExpandSelectTreeNode;
import org.apache.olingo.odata2.api.uri.NavigationPropertySegment;
import org.apache.olingo.odata2.api.uri.SelectItem;

/* JADX INFO: loaded from: classes5.dex */
public class ExpandSelectTreeCreator {
    private List<ArrayList<NavigationPropertySegment>> initialExpand;
    private List<SelectItem> initialSelect;

    public ExpandSelectTreeCreator(List<SelectItem> list, List<ArrayList<NavigationPropertySegment>> list2) {
        if (list != null) {
            this.initialSelect = list;
        } else {
            this.initialSelect = Collections.EMPTY_LIST;
        }
        if (list2 != null) {
            this.initialExpand = list2;
        } else {
            this.initialExpand = Collections.EMPTY_LIST;
        }
    }

    public ExpandSelectTreeNodeImpl create() throws EdmException {
        ExpandSelectTreeNodeImpl expandSelectTreeNodeImpl = new ExpandSelectTreeNodeImpl();
        if (!this.initialSelect.isEmpty()) {
            createSelectTree(expandSelectTreeNodeImpl);
        } else {
            expandSelectTreeNodeImpl.setExplicitlySelected();
        }
        mergeExpandTree(expandSelectTreeNodeImpl);
        consolidate(expandSelectTreeNodeImpl);
        return expandSelectTreeNodeImpl;
    }

    /* JADX INFO: renamed from: org.apache.olingo.odata2.core.uri.ExpandSelectTreeCreator$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$apache$olingo$odata2$core$uri$ExpandSelectTreeNodeImpl$AllKinds;

        static {
            int[] iArr = new int[ExpandSelectTreeNodeImpl.AllKinds.values().length];
            $SwitchMap$org$apache$olingo$odata2$core$uri$ExpandSelectTreeNodeImpl$AllKinds = iArr;
            try {
                iArr[ExpandSelectTreeNodeImpl.AllKinds.EXPLICITLYTRUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$ExpandSelectTreeNodeImpl$AllKinds[ExpandSelectTreeNodeImpl.AllKinds.IMPLICITLYTRUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$core$uri$ExpandSelectTreeNodeImpl$AllKinds[ExpandSelectTreeNodeImpl.AllKinds.FALSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void consolidate(ExpandSelectTreeNodeImpl expandSelectTreeNodeImpl) {
        int i = AnonymousClass1.$SwitchMap$org$apache$olingo$odata2$core$uri$ExpandSelectTreeNodeImpl$AllKinds[expandSelectTreeNodeImpl.getAllKind().ordinal()];
        if (i == 1 || i == 2) {
            consolidateTrueNode(expandSelectTreeNodeImpl);
        } else {
            if (i != 3) {
                return;
            }
            consolidateFalseNode(expandSelectTreeNodeImpl);
        }
    }

    private void consolidateFalseNode(ExpandSelectTreeNodeImpl expandSelectTreeNodeImpl) {
        for (Map.Entry<String, ExpandSelectTreeNode> entry : expandSelectTreeNodeImpl.getLinks().entrySet()) {
            ExpandSelectTreeNodeImpl expandSelectTreeNodeImpl2 = (ExpandSelectTreeNodeImpl) entry.getValue();
            if (!expandSelectTreeNodeImpl2.isExpanded()) {
                expandSelectTreeNodeImpl.putLink(entry.getKey(), null);
            } else {
                consolidate(expandSelectTreeNodeImpl2);
            }
        }
    }

    private void consolidateTrueNode(ExpandSelectTreeNodeImpl expandSelectTreeNodeImpl) {
        Set<Map.Entry<String, ExpandSelectTreeNode>> setEntrySet = expandSelectTreeNodeImpl.getLinks().entrySet();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, ExpandSelectTreeNode> entry : setEntrySet) {
            ExpandSelectTreeNodeImpl expandSelectTreeNodeImpl2 = (ExpandSelectTreeNodeImpl) entry.getValue();
            if (expandSelectTreeNodeImpl2.isExpanded() && expandSelectTreeNodeImpl.isExplicitlySelected()) {
                expandSelectTreeNodeImpl2.setExplicitlySelected();
                consolidate(expandSelectTreeNodeImpl2);
            } else if (expandSelectTreeNodeImpl2.isExpanded()) {
                consolidate(expandSelectTreeNodeImpl2);
            } else {
                arrayList.add(entry.getKey());
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            expandSelectTreeNodeImpl.removeLink((String) it2.next());
        }
    }

    private void createSelectTree(ExpandSelectTreeNodeImpl expandSelectTreeNodeImpl) throws EdmException {
        for (SelectItem selectItem : this.initialSelect) {
            Iterator<NavigationPropertySegment> it2 = selectItem.getNavigationPropertySegments().iterator();
            ExpandSelectTreeNodeImpl expandSelectTreeNodeImplAddSelectNode = expandSelectTreeNodeImpl;
            while (it2.hasNext()) {
                expandSelectTreeNodeImplAddSelectNode = addSelectNode(expandSelectTreeNodeImplAddSelectNode, it2.next().getNavigationProperty().getName());
            }
            if (selectItem.getProperty() != null) {
                expandSelectTreeNodeImplAddSelectNode.addProperty(selectItem.getProperty());
            } else if (selectItem.isStar()) {
                expandSelectTreeNodeImplAddSelectNode.setAllExplicitly();
            } else {
                expandSelectTreeNodeImplAddSelectNode.setExplicitlySelected();
            }
        }
    }

    private ExpandSelectTreeNodeImpl addSelectNode(ExpandSelectTreeNodeImpl expandSelectTreeNodeImpl, String str) {
        Map<String, ExpandSelectTreeNode> links = expandSelectTreeNodeImpl.getLinks();
        if (!links.containsKey(str)) {
            ExpandSelectTreeNodeImpl expandSelectTreeNodeImpl2 = new ExpandSelectTreeNodeImpl();
            expandSelectTreeNodeImpl.putLink(str, expandSelectTreeNodeImpl2);
            if (expandSelectTreeNodeImpl.isExplicitlySelected()) {
                expandSelectTreeNodeImpl2.setExplicitlySelected();
                return expandSelectTreeNodeImpl2;
            }
            if (expandSelectTreeNodeImpl.getAllKind() == ExpandSelectTreeNodeImpl.AllKinds.IMPLICITLYTRUE) {
                expandSelectTreeNodeImpl.setAllKindFalse();
            }
            return expandSelectTreeNodeImpl2;
        }
        return (ExpandSelectTreeNodeImpl) links.get(str);
    }

    private void mergeExpandTree(ExpandSelectTreeNodeImpl expandSelectTreeNodeImpl) throws EdmException {
        Iterator<ArrayList<NavigationPropertySegment>> it2 = this.initialExpand.iterator();
        while (it2.hasNext()) {
            Iterator<NavigationPropertySegment> it3 = it2.next().iterator();
            ExpandSelectTreeNodeImpl expandSelectTreeNodeImplAddExpandNode = expandSelectTreeNodeImpl;
            while (it3.hasNext() && (expandSelectTreeNodeImplAddExpandNode = addExpandNode(expandSelectTreeNodeImplAddExpandNode, it3.next().getNavigationProperty().getName())) != null) {
            }
        }
    }

    private ExpandSelectTreeNodeImpl addExpandNode(ExpandSelectTreeNodeImpl expandSelectTreeNodeImpl, String str) {
        Map<String, ExpandSelectTreeNode> links = expandSelectTreeNodeImpl.getLinks();
        if (!links.containsKey(str)) {
            if (!expandSelectTreeNodeImpl.isExplicitlySelected() && (!expandSelectTreeNodeImpl.isExplicitlySelected() || !expandSelectTreeNodeImpl.isExpanded())) {
                return null;
            }
            ExpandSelectTreeNodeImpl expandSelectTreeNodeImpl2 = new ExpandSelectTreeNodeImpl();
            expandSelectTreeNodeImpl2.setExpanded();
            expandSelectTreeNodeImpl2.setExplicitlySelected();
            expandSelectTreeNodeImpl.putLink(str, expandSelectTreeNodeImpl2);
            return expandSelectTreeNodeImpl2;
        }
        ExpandSelectTreeNodeImpl expandSelectTreeNodeImpl3 = (ExpandSelectTreeNodeImpl) links.get(str);
        expandSelectTreeNodeImpl3.setExpanded();
        return expandSelectTreeNodeImpl3;
    }
}
