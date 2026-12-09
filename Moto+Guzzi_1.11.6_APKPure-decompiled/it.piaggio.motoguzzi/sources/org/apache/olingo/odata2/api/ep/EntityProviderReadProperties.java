package org.apache.olingo.odata2.api.ep;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.apache.olingo.odata2.api.ep.callback.OnReadInlineContent;

/* JADX INFO: loaded from: classes5.dex */
public class EntityProviderReadProperties {
    private OnReadInlineContent callback;
    private boolean merge;
    private final Map<String, Object> typeMappings;
    private final Map<String, String> validatedPrefix2NamespaceUri;
    private boolean validatingFacets;

    private EntityProviderReadProperties() {
        this.validatingFacets = true;
        this.typeMappings = new HashMap();
        this.validatedPrefix2NamespaceUri = new HashMap();
    }

    public static EntityProviderReadPropertiesBuilder init() {
        return new EntityProviderReadPropertiesBuilder();
    }

    public static EntityProviderReadPropertiesBuilder initFrom(EntityProviderReadProperties entityProviderReadProperties) {
        return new EntityProviderReadPropertiesBuilder(entityProviderReadProperties);
    }

    public Map<String, String> getValidatedPrefixNamespaceUris() {
        return Collections.unmodifiableMap(this.validatedPrefix2NamespaceUri);
    }

    public Map<String, Object> getTypeMappings() {
        return Collections.unmodifiableMap(this.typeMappings);
    }

    public OnReadInlineContent getCallback() {
        return this.callback;
    }

    public boolean getMergeSemantic() {
        return this.merge;
    }

    public boolean isValidatingFacets() {
        return this.validatingFacets;
    }

    public static class EntityProviderReadPropertiesBuilder {
        private final EntityProviderReadProperties properties;

        public EntityProviderReadPropertiesBuilder() {
            this.properties = new EntityProviderReadProperties();
        }

        public EntityProviderReadPropertiesBuilder(EntityProviderReadProperties entityProviderReadProperties) {
            EntityProviderReadProperties entityProviderReadProperties2 = new EntityProviderReadProperties();
            this.properties = entityProviderReadProperties2;
            entityProviderReadProperties2.merge = entityProviderReadProperties.merge;
            entityProviderReadProperties2.callback = entityProviderReadProperties.callback;
            addValidatedPrefixes(entityProviderReadProperties.validatedPrefix2NamespaceUri);
            addTypeMappings(entityProviderReadProperties.typeMappings);
            entityProviderReadProperties2.validatingFacets = entityProviderReadProperties.validatingFacets;
        }

        public EntityProviderReadPropertiesBuilder mergeSemantic(boolean z) {
            this.properties.merge = z;
            return this;
        }

        public EntityProviderReadPropertiesBuilder callback(OnReadInlineContent onReadInlineContent) {
            this.properties.callback = onReadInlineContent;
            return this;
        }

        public EntityProviderReadPropertiesBuilder addValidatedPrefixes(Map<String, String> map) {
            if (map != null) {
                this.properties.validatedPrefix2NamespaceUri.putAll(map);
            }
            return this;
        }

        public EntityProviderReadPropertiesBuilder addTypeMappings(Map<String, Object> map) {
            if (map != null) {
                this.properties.typeMappings.putAll(map);
            }
            return this;
        }

        public EntityProviderReadPropertiesBuilder isValidatingFacets(boolean z) {
            this.properties.validatingFacets = z;
            return this;
        }

        public EntityProviderReadProperties build() {
            return this.properties;
        }
    }
}
