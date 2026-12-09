package com.piaggio.bike.utils;

import android.content.Context;
import com.bumptech.glide.Glide;
import com.bumptech.glide.GlideBuilder;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.cache.LruResourceCache;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.model.ModelCache;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import com.bumptech.glide.load.model.stream.BaseGlideUrlLoader;
import com.bumptech.glide.module.AppGlideModule;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: GlideModule.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J \u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/piaggio/bike/utils/GlideUtils;", "Lcom/bumptech/glide/module/AppGlideModule;", "<init>", "()V", "cacheSize", "", "applyOptions", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "builder", "Lcom/bumptech/glide/GlideBuilder;", "registerComponents", "glide", "Lcom/bumptech/glide/Glide;", "registry", "Lcom/bumptech/glide/Registry;", "isManifestParsingEnabled", "", "CustomBaseGlideUrlLoader", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GlideUtils extends AppGlideModule {
    private final long cacheSize = 10485760;

    @Override // com.bumptech.glide.module.AppGlideModule
    public boolean isManifestParsingEnabled() {
        return false;
    }

    @Override // com.bumptech.glide.module.AppGlideModule, com.bumptech.glide.module.AppliesOptions
    public void applyOptions(Context context, GlideBuilder builder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.setMemoryCache(new LruResourceCache(this.cacheSize));
    }

    @Override // com.bumptech.glide.module.LibraryGlideModule, com.bumptech.glide.module.RegistersComponents
    public void registerComponents(Context context, Glide glide, Registry registry) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(glide, "glide");
        Intrinsics.checkNotNullParameter(registry, "registry");
        registry.append(String.class, InputStream.class, CustomBaseGlideUrlLoader.factory);
    }

    /* JADX INFO: compiled from: GlideModule.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B/\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\b¢\u0006\u0004\b\t\u0010\nJ*\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u0002H\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/piaggio/bike/utils/GlideUtils$CustomBaseGlideUrlLoader;", "Lcom/bumptech/glide/load/model/stream/BaseGlideUrlLoader;", "", "concreteLoader", "Lcom/bumptech/glide/load/model/ModelLoader;", "Lcom/bumptech/glide/load/model/GlideUrl;", "Ljava/io/InputStream;", "modelCache", "Lcom/bumptech/glide/load/model/ModelCache;", "<init>", "(Lcom/bumptech/glide/load/model/ModelLoader;Lcom/bumptech/glide/load/model/ModelCache;)V", "pattern", "Ljava/util/regex/Pattern;", "getUrl", DeviceRequestsHelper.DEVICE_INFO_MODEL, ViewHierarchyConstants.DIMENSION_WIDTH_KEY, "", ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "Lcom/bumptech/glide/load/Options;", "handles", "", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CustomBaseGlideUrlLoader extends BaseGlideUrlLoader<String> {
        private final Pattern pattern;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final ModelCache<String, GlideUrl> urlCache = new ModelCache<>(150);
        public static final ModelLoaderFactory<String, InputStream> factory = new ModelLoaderFactory<String, InputStream>() { // from class: com.piaggio.bike.utils.GlideUtils$CustomBaseGlideUrlLoader$Companion$factory$1
            @Override // com.bumptech.glide.load.model.ModelLoaderFactory
            public void teardown() {
            }

            @Override // com.bumptech.glide.load.model.ModelLoaderFactory
            public ModelLoader<String, InputStream> build(MultiModelLoaderFactory multiFactory) {
                Intrinsics.checkNotNullParameter(multiFactory, "multiFactory");
                ModelLoader modelLoaderBuild = multiFactory.build(GlideUrl.class, InputStream.class);
                Intrinsics.checkNotNullExpressionValue(modelLoaderBuild, "build(...)");
                return new GlideUtils.CustomBaseGlideUrlLoader(modelLoaderBuild, GlideUtils.CustomBaseGlideUrlLoader.INSTANCE.getUrlCache());
            }
        };

        @Override // com.bumptech.glide.load.model.ModelLoader
        public boolean handles(String model) {
            Intrinsics.checkNotNullParameter(model, "model");
            return true;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CustomBaseGlideUrlLoader(ModelLoader<GlideUrl, InputStream> concreteLoader, ModelCache<String, GlideUrl> modelCache) {
            super(concreteLoader, modelCache);
            Intrinsics.checkNotNullParameter(concreteLoader, "concreteLoader");
            Intrinsics.checkNotNullParameter(modelCache, "modelCache");
            Pattern patternCompile = Pattern.compile("__w-((?:-?\\d+)+)__");
            Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
            this.pattern = patternCompile;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.bumptech.glide.load.model.stream.BaseGlideUrlLoader
        public String getUrl(String model, int width, int height, Options options) {
            String strGroup;
            List listSplit$default;
            Intrinsics.checkNotNullParameter(model, "model");
            Matcher matcher = this.pattern.matcher(model);
            if (matcher.find() && (strGroup = matcher.group(1)) != null && (listSplit$default = StringsKt.split$default((CharSequence) strGroup, new String[]{"-"}, false, 0, 6, (Object) null)) != null) {
                Iterator it2 = listSplit$default.iterator();
                while (it2.hasNext()) {
                    Integer.parseInt((String) it2.next());
                }
            }
            return model;
        }

        /* JADX INFO: compiled from: GlideModule.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\u000b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/piaggio/bike/utils/GlideUtils$CustomBaseGlideUrlLoader$Companion;", "", "<init>", "()V", "urlCache", "Lcom/bumptech/glide/load/model/ModelCache;", "", "Lcom/bumptech/glide/load/model/GlideUrl;", "getUrlCache", "()Lcom/bumptech/glide/load/model/ModelCache;", "factory", "Lcom/bumptech/glide/load/model/ModelLoaderFactory;", "Ljava/io/InputStream;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final ModelCache<String, GlideUrl> getUrlCache() {
                return CustomBaseGlideUrlLoader.urlCache;
            }
        }
    }
}
