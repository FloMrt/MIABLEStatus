package com.here.services.location;

import com.here.posclient.UpdateOptions;
import com.here.services.common.Types;
import java.util.EnumSet;

/* JADX INFO: loaded from: classes4.dex */
public class OptionsChangedEvent {
    private final EnumSet<Types.Source> mDisabledSources;
    private final EnumSet<Types.Technology> mDisabledTechnologies;
    private final EnumSet<Types.Source> mRequestedSources;
    private final EnumSet<Types.Technology> mRequestedTechnologies;

    public OptionsChangedEvent(UpdateOptions updateOptions, UpdateOptions updateOptions2) {
        EnumSet<Types.Source> sourceSet = updateOptions.getSourceSet();
        this.mRequestedSources = sourceSet;
        EnumSet enumSetClone = sourceSet.clone();
        this.mDisabledSources = enumSetClone;
        enumSetClone.removeAll(updateOptions2.getSourceSet());
        EnumSet<Types.Technology> technologySet = updateOptions.getTechnologySet();
        this.mRequestedTechnologies = technologySet;
        EnumSet enumSetClone2 = technologySet.clone();
        this.mDisabledTechnologies = enumSetClone2;
        enumSetClone2.removeAll(updateOptions2.getTechnologySet());
    }

    public boolean hasChanged() {
        return (this.mDisabledSources.isEmpty() && this.mDisabledTechnologies.isEmpty()) ? false : true;
    }

    public EnumSet<Types.Source> getRequestedSources() {
        return this.mRequestedSources.clone();
    }

    public EnumSet<Types.Source> getDisabledSources() {
        return this.mDisabledSources.clone();
    }

    public EnumSet<Types.Technology> getRequestedTechnologies() {
        return this.mRequestedTechnologies.clone();
    }

    public EnumSet<Types.Technology> getDisabledTechnologies() {
        return this.mDisabledTechnologies.clone();
    }
}
