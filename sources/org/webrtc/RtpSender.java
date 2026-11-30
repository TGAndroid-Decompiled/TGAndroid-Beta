package org.webrtc;

import java.util.List;
import org.webrtc.NativeLifecycleLock;
public class RtpSender {
    private MediaStreamTrack cachedTrack;
    private final DtmfSender dtmfSender;
    final NativeLifecycleLock lifecycleLock;
    private boolean ownsTrack = true;

    public interface Natives {
        long getDtmfSender(long j);

        String getId(long j);

        String getMediaType(long j);

        RtpParameters getParameters(long j);

        List<String> getStreams(long j);

        long getTrack(long j);

        void setFrameEncryptor(long j, long j2);

        boolean setParameters(long j, RtpParameters rtpParameters);

        void setStreams(long j, List<String> list);

        boolean setTrack(long j, long j2);
    }

    public RtpSender(long j) {
        this.lifecycleLock = new NativeLifecycleLock("RtpSender", j);
        this.cachedTrack = MediaStreamTrack.createMediaStreamTrack(RtpSenderJni.get().getTrack(j));
        if (RtpSenderJni.get().getMediaType(j).equalsIgnoreCase("audio")) {
            long dtmfSender = RtpSenderJni.get().getDtmfSender(j);
            this.dtmfSender = dtmfSender != 0 ? new DtmfSender(dtmfSender) : null;
            return;
        }
        this.dtmfSender = null;
    }

    public static Boolean b(RtpSender rtpSender, MediaStreamTrack mediaStreamTrack, boolean z, long j) {
        return rtpSender.lambda$setTrack$1(mediaStreamTrack, z, j);
    }

    public static RtpParameters e(long j) {
        return lambda$getParameters$5(j);
    }

    public static List f(long j) {
        return lambda$getStreams$3(j);
    }

    public static String i(long j) {
        return lambda$id$6(j);
    }

    public void lambda$dispose$8(long j) {
        DtmfSender dtmfSender = this.dtmfSender;
        if (dtmfSender != null) {
            dtmfSender.dispose();
        }
        MediaStreamTrack mediaStreamTrack = this.cachedTrack;
        if (mediaStreamTrack != null && this.ownsTrack) {
            mediaStreamTrack.dispose();
        }
        JniCommon.nativeReleaseRef(j);
    }

    public static RtpParameters lambda$getParameters$5(long j) {
        return RtpSenderJni.get().getParameters(j);
    }

    public static List lambda$getStreams$3(long j) {
        return RtpSenderJni.get().getStreams(j);
    }

    public static String lambda$id$6(long j) {
        return RtpSenderJni.get().getId(j);
    }

    public static void lambda$setFrameEncryptor$7(FrameEncryptor frameEncryptor, long j) {
        RtpSenderJni.get().setFrameEncryptor(j, frameEncryptor.getNativeFrameEncryptor());
    }

    public static Boolean lambda$setParameters$4(RtpParameters rtpParameters, long j) {
        return Boolean.valueOf(RtpSenderJni.get().setParameters(j, rtpParameters));
    }

    public static void lambda$setStreams$2(List list, long j) {
        RtpSenderJni.get().setStreams(j, list);
    }

    public static Boolean lambda$setTrack$0(long j, long j2) {
        return Boolean.valueOf(RtpSenderJni.get().setTrack(j, j2));
    }

    public Boolean lambda$setTrack$1(MediaStreamTrack mediaStreamTrack, boolean z, long j) {
        boolean booleanValue;
        if (mediaStreamTrack == null) {
            booleanValue = RtpSenderJni.get().setTrack(j, 0L);
        } else {
            booleanValue = ((Boolean) mediaStreamTrack.lifecycleLock.callOrDefault((NativeLifecycleLock.NativePointerCallable<g40>) new g40((byte) 5, j), (g40) Boolean.FALSE)).booleanValue();
        }
        if (!booleanValue) {
            return Boolean.FALSE;
        }
        MediaStreamTrack mediaStreamTrack2 = this.cachedTrack;
        if (mediaStreamTrack2 != null && this.ownsTrack) {
            mediaStreamTrack2.dispose();
        }
        this.cachedTrack = mediaStreamTrack;
        this.ownsTrack = z;
        return Boolean.TRUE;
    }

    public void dispose() {
        this.lifecycleLock.dispose(new ud9(this, (byte) 19));
    }

    public DtmfSender dtmf() {
        return this.dtmfSender;
    }

    public long getNativeRtpSender() {
        return this.lifecycleLock.getNativePointer();
    }

    public RtpParameters getParameters() {
        return (RtpParameters) this.lifecycleLock.call(new q09((byte) 23));
    }

    public List<String> getStreams() {
        return (List) this.lifecycleLock.call(new q09((byte) 24));
    }

    public String id() {
        return (String) this.lifecycleLock.call(new q09((byte) 22));
    }

    public void setFrameEncryptor(FrameEncryptor frameEncryptor) {
        this.lifecycleLock.run(new ud9(frameEncryptor, (byte) 17));
    }

    public boolean setParameters(RtpParameters rtpParameters) {
        return ((Boolean) this.lifecycleLock.call(new ud9(rtpParameters, (byte) 18))).booleanValue();
    }

    public void setStreams(List<String> list) {
        this.lifecycleLock.run(new du9(list));
    }

    public boolean setTrack(MediaStreamTrack mediaStreamTrack, boolean z) {
        return ((Boolean) this.lifecycleLock.callOrDefault((NativeLifecycleLock.NativePointerCallable<ah>) new ah(this, mediaStreamTrack, z, (byte) 12), (ah) Boolean.FALSE)).booleanValue();
    }

    public MediaStreamTrack track() {
        return this.cachedTrack;
    }
}
