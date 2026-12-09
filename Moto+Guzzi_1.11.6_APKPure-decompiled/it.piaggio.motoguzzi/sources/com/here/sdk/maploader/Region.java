package com.here.sdk.maploader;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class Region {
    public RegionId regionId;
    RegionId parentId = new RegionId(0);
    public String name = "";
    public long sizeOnDiskInBytes = 0;
    public long sizeOnNetworkInBytes = 0;
    public List<Region> childRegions = null;

    public Region(RegionId regionId) {
        this.regionId = regionId;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Region)) {
            return false;
        }
        Region region = (Region) obj;
        return Objects.equals(this.regionId, region.regionId) && Objects.equals(this.parentId, region.parentId) && Objects.equals(this.name, region.name) && this.sizeOnDiskInBytes == region.sizeOnDiskInBytes && this.sizeOnNetworkInBytes == region.sizeOnNetworkInBytes && Objects.equals(this.childRegions, region.childRegions);
    }

    public int hashCode() {
        RegionId regionId = this.regionId;
        int iHashCode = (217 + (regionId != null ? regionId.hashCode() : 0)) * 31;
        RegionId regionId2 = this.parentId;
        int iHashCode2 = (iHashCode + (regionId2 != null ? regionId2.hashCode() : 0)) * 31;
        String str = this.name;
        int iHashCode3 = str != null ? str.hashCode() : 0;
        long j = this.sizeOnDiskInBytes;
        int i = (((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.sizeOnNetworkInBytes;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        List<Region> list = this.childRegions;
        return i2 + (list != null ? list.hashCode() : 0);
    }
}
