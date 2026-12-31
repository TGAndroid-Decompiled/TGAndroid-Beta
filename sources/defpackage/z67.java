package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class z67 extends TLObject {
    public final fac a;
    public int b;

    public z67(fac facVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        this.b = 0;
        this.a = facVar;
        if (facVar.voiceTranscription != null) {
            i = 1;
        } else {
            i = 0;
        }
        this.b = i;
        if (facVar.voiceTranscriptionForce) {
            i2 = 2;
        } else {
            i2 = 0;
        }
        int i10 = i | i2;
        this.b = i10;
        if (facVar.originalLanguage != null) {
            i3 = 4;
        } else {
            i3 = 0;
        }
        int i11 = i10 | i3;
        this.b = i11;
        if (facVar.translatedToLanguage != null) {
            i4 = 8;
        } else {
            i4 = 0;
        }
        int i12 = i11 | i4;
        this.b = i12;
        if (facVar.translatedText != null) {
            i5 = 16;
        } else {
            i5 = 0;
        }
        int i13 = i12 | i5;
        this.b = i13;
        if (facVar.translatedPoll != null) {
            i6 = 32;
        } else {
            i6 = 0;
        }
        int i14 = i13 | i6;
        this.b = i14;
        if (facVar.errorAllowedPriceStars != 0) {
            i7 = 64;
        } else {
            i7 = 0;
        }
        int i15 = i14 | i7;
        this.b = i15;
        if (facVar.errorNewPriceStars != 0) {
            i8 = 128;
        } else {
            i8 = 0;
        }
        int i16 = i15 | i8;
        this.b = i16;
        if (facVar.translatedVoiceTranscription != null) {
            i9 = 256;
        } else {
            i9 = 0;
        }
        int i17 = i16 | i9;
        this.b = i17;
        if (facVar.summaryText != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i17, 1024, z);
        this.b = flag;
        if (facVar.translatedSummaryText != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag2 = TLObject.setFlag(flag, 2048, z2);
        this.b = flag2;
        if (facVar.translatedSummaryLanguage != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        int flag3 = TLObject.setFlag(flag2, 4096, z3);
        this.b = flag3;
        if (facVar.translatedRichMessage != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        int flag4 = TLObject.setFlag(flag3, 8192, z4);
        this.b = flag4;
        gac gacVar = facVar.action;
        if ((gacVar instanceof xbc) && ((xbc) gacVar).comment_encrypted_preparing) {
            z5 = true;
        } else {
            z5 = false;
        }
        int flag5 = TLObject.setFlag(flag4, 16384, z5);
        this.b = flag5;
        int flag6 = TLObject.setFlag(flag5, 32768, facVar.voiceTranscriptionLocal);
        this.b = flag6;
        if (facVar.voiceTranscriptionWords != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        int flag7 = TLObject.setFlag(flag6, 65536, z6);
        this.b = flag7;
        int flag8 = TLObject.setFlag(flag7, 131072, facVar.voiceTranscriptionExpanded);
        this.b = flag8;
        this.b = TLObject.setFlag(flag8, 262144, facVar.videoSpeechLanguage != null);
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        boolean z2;
        ccf ccfVar;
        boolean z3;
        boolean z4 = true;
        int readInt32 = inputSerializedData.readInt32(true);
        this.b = readInt32;
        fac facVar = this.a;
        gac gacVar = facVar.action;
        if (gacVar instanceof xbc) {
            xbc xbcVar = (xbc) gacVar;
            if (!xbcVar.comment_encrypted && TLObject.hasFlag(readInt32, 16384)) {
                z3 = true;
            } else {
                z3 = false;
            }
            xbcVar.comment_encrypted_preparing = z3;
        }
        if ((this.b & 1) != 0) {
            facVar.voiceTranscription = inputSerializedData.readString(z);
        }
        int i = this.b;
        if ((i & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        facVar.voiceTranscriptionForce = z2;
        if ((i & 512) == 0) {
            z4 = false;
        }
        facVar.summarizedOpen = z4;
        facVar.voiceTranscriptionOpen = inputSerializedData.readBool(z);
        facVar.voiceTranscriptionFinal = inputSerializedData.readBool(z);
        facVar.voiceTranscriptionRated = inputSerializedData.readBool(z);
        facVar.voiceTranscriptionId = inputSerializedData.readInt64(z);
        facVar.premiumEffectWasPlayed = inputSerializedData.readBool(z);
        if ((this.b & 4) != 0) {
            facVar.originalLanguage = inputSerializedData.readString(z);
        }
        if ((this.b & 8) != 0) {
            facVar.translatedToLanguage = inputSerializedData.readString(z);
        }
        if ((this.b & 16) != 0) {
            facVar.translatedText = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        String str = null;
        if ((this.b & 32) != 0) {
            int readInt322 = inputSerializedData.readInt32(z);
            if (613759672 != readInt322) {
                ccfVar = null;
            } else {
                ccfVar = new ccf();
            }
            facVar.translatedPoll = (ccf) TLObject.TLdeserialize(ccf.class, ccfVar, inputSerializedData, readInt322, z);
        }
        if ((this.b & 64) != 0) {
            facVar.errorAllowedPriceStars = inputSerializedData.readInt64(z);
        }
        if ((this.b & 128) != 0) {
            facVar.errorNewPriceStars = inputSerializedData.readInt64(z);
        }
        if ((this.b & 256) != 0) {
            facVar.translatedVoiceTranscription = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.b, 1024)) {
            facVar.summaryText = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.b, 2048)) {
            facVar.translatedSummaryText = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.b, 4096)) {
            facVar.translatedSummaryLanguage = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.b, 8192)) {
            facVar.translatedRichMessage = trc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        facVar.voiceTranscriptionLocal = TLObject.hasFlag(this.b, 32768);
        facVar.voiceTranscriptionExpanded = TLObject.hasFlag(this.b, 131072);
        if (TLObject.hasFlag(this.b, 65536)) {
            int readInt323 = inputSerializedData.readInt32(z);
            facVar.voiceTranscriptionWords = new int[readInt323];
            for (int i2 = 0; i2 < readInt323; i2++) {
                facVar.voiceTranscriptionWords[i2] = inputSerializedData.readInt32(z);
            }
        } else {
            facVar.voiceTranscriptionWords = null;
        }
        if (TLObject.hasFlag(this.b, 262144)) {
            str = inputSerializedData.readString(z);
        }
        facVar.videoSpeechLanguage = str;
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        int i;
        int i2;
        outputSerializedData.writeInt32(1);
        fac facVar = this.a;
        boolean z = facVar.voiceTranscriptionForce;
        int i3 = this.b;
        if (z) {
            i = i3 | 2;
        } else {
            i = i3 & (-3);
        }
        this.b = i;
        if (facVar.summarizedOpen) {
            i2 = i | 512;
        } else {
            i2 = i & (-513);
        }
        this.b = i2;
        outputSerializedData.writeInt32(i2);
        if ((this.b & 1) != 0) {
            outputSerializedData.writeString(facVar.voiceTranscription);
        }
        outputSerializedData.writeBool(facVar.voiceTranscriptionOpen);
        outputSerializedData.writeBool(facVar.voiceTranscriptionFinal);
        outputSerializedData.writeBool(facVar.voiceTranscriptionRated);
        outputSerializedData.writeInt64(facVar.voiceTranscriptionId);
        outputSerializedData.writeBool(facVar.premiumEffectWasPlayed);
        if ((this.b & 4) != 0) {
            outputSerializedData.writeString(facVar.originalLanguage);
        }
        if ((this.b & 8) != 0) {
            outputSerializedData.writeString(facVar.translatedToLanguage);
        }
        if ((this.b & 16) != 0) {
            facVar.translatedText.serializeToStream(outputSerializedData);
        }
        if ((this.b & 32) != 0) {
            facVar.translatedPoll.serializeToStream(outputSerializedData);
        }
        if ((this.b & 64) != 0) {
            outputSerializedData.writeInt64(facVar.errorAllowedPriceStars);
        }
        if ((this.b & 128) != 0) {
            outputSerializedData.writeInt64(facVar.errorNewPriceStars);
        }
        if ((this.b & 256) != 0) {
            facVar.translatedVoiceTranscription.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.b, 1024)) {
            facVar.summaryText.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.b, 2048)) {
            facVar.translatedSummaryText.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.b, 4096)) {
            outputSerializedData.writeString(facVar.translatedSummaryLanguage);
        }
        if (TLObject.hasFlag(this.b, 8192)) {
            facVar.translatedRichMessage.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.b, 65536)) {
            outputSerializedData.writeInt32(facVar.voiceTranscriptionWords.length);
            for (int i4 : facVar.voiceTranscriptionWords) {
                outputSerializedData.writeInt32(i4);
            }
        }
        if (TLObject.hasFlag(this.b, 262144)) {
            outputSerializedData.writeString(facVar.videoSpeechLanguage);
        }
    }
}
