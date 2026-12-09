package com.appdoit.utils.data;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ListExtension.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001aH\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u0012\u0012\u0004\u0012\u0002H\u00020\u0003j\b\u0012\u0004\u0012\u0002H\u0002`\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\t0\bH\u0086\bø\u0001\u0000\u001ab\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\n*\u0012\u0012\u0004\u0012\u0002H\u00020\u0003j\b\u0012\u0004\u0012\u0002H\u0002`\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\n0\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u0002H\u00020\bH\u0086\bø\u0001\u0000\u001aN\u0010\f\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\n*\u0012\u0012\u0004\u0012\u0002H\u00020\u0003j\b\u0012\u0004\u0012\u0002H\u0002`\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\n0\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u0002H\u00020\bH\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\r"}, d2 = {"addAllIf", "", "Item", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "collections", "", "predicate", "Lkotlin/Function1;", "", "AddItem", "mapper", "addAll", "appdoitUtils_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ListExtensionKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <Item> void addAllIf(ArrayList<Item> arrayList, Collection<? extends Item> collections, Function1<? super Item, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        Intrinsics.checkNotNullParameter(collections, "collections");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        for (Item item : collections) {
            if (predicate.invoke(item).booleanValue()) {
                arrayList.add(item);
            }
        }
    }

    public static final <Item, AddItem> void addAllIf(ArrayList<Item> arrayList, Collection<? extends AddItem> collections, Function1<? super AddItem, Boolean> predicate, Function1<? super AddItem, ? extends Item> mapper) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        Intrinsics.checkNotNullParameter(collections, "collections");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        for (AddItem additem : collections) {
            if (predicate.invoke(additem).booleanValue()) {
                arrayList.add(mapper.invoke(additem));
            }
        }
    }

    public static final <Item, AddItem> void addAll(ArrayList<Item> arrayList, Collection<? extends AddItem> collections, Function1<? super AddItem, ? extends Item> mapper) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        Intrinsics.checkNotNullParameter(collections, "collections");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        Iterator<? extends AddItem> it2 = collections.iterator();
        while (it2.hasNext()) {
            arrayList.add(mapper.invoke(it2.next()));
        }
    }
}
