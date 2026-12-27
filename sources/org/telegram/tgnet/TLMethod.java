package org.telegram.tgnet;

import org.telegram.tgnet.TLObject;
public abstract class TLMethod<T extends TLObject> extends TLObject {
    public abstract T deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z);

    @Override
    public abstract String getName();

    public String toString() {
        return getName() + "@" + Integer.toHexString(hashCode());
    }
}
