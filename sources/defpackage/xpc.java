package defpackage;

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
public enum xpc implements TLEnum {
    privacyKeyAbout(-1534675103),
    privacyKeyAddedByPhone(1124062251),
    privacyKeyBirthday(536913176),
    privacyKeyChatInvite(1343122938),
    privacyKeyForwards(1777096355),
    privacyKeyNoPaidMessages(399722706),
    privacyKeyPhoneCall(1030105979),
    privacyKeyPhoneNumber(-778378131),
    privacyKeyPhoneP2P(961092808),
    privacyKeyProfilePhoto(-1777000467),
    privacyKeySavedMusic(-8759525),
    privacyKeyStarGiftsAutoSave(749010424),
    privacyKeyStatusTimestamp(-1137792208),
    privacyKeyVoiceMessages(110621716);
    
    private final int constructor;

    xpc(int i) {
        this.constructor = i;
    }

    @Override
    public final boolean is(TLObject tLObject) {
        return loa.d(this, tLObject);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
