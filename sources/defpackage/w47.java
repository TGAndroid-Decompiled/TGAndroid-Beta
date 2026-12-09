package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
public final class w47 implements uv2, h57, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer, kbc, hr5, CallAudioDevice.SamplesCallback, vm0 {
    public final byte a;

    public w47(byte b) {
        this.a = b;
    }

    public static void b(Object obj) {
        throw new AssertionError(obj);
    }

    @Override
    public final boolean a(int i, int i2, int i3, int i4, int i5) {
        if (i2 != 67 || i3 != 79 || i4 != 77 || (i5 != 77 && i != 2)) {
            if (i2 == 77 && i3 == 76 && i4 == 76) {
                if (i5 == 84 || i == 2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override
    public final void accept(Object obj) {
        po8 po8Var = (po8) obj;
        switch (this.a) {
            case 0:
                po8Var.a0();
                return;
            case 1:
            case 4:
            case 6:
            case 10:
            default:
                po8Var.stop();
                return;
            case 2:
                po8Var.E();
                return;
            case 3:
                po8Var.a();
                return;
            case 5:
                po8Var.t();
                return;
            case 7:
                po8Var.b();
                return;
            case 8:
                po8Var.L0();
                return;
            case 9:
                po8Var.S();
                return;
            case 11:
                po8Var.K0();
                return;
            case 12:
                po8Var.J0();
                return;
        }
    }

    @Override
    public final Object apply(Object obj) {
        rl7 rl7Var = (rl7) obj;
        rl7Var.getClass();
        c59 c59Var = u49.a;
        c59Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            c59Var.b(rl7Var, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override
    public final Object call(long j) {
        switch (this.a) {
            case 15:
                return MediaSource.c(j);
            case 16:
                return MediaStream.h(j);
            case 17:
                return MediaStreamTrack.c(j);
            case 18:
                return MediaStreamTrack.d(j);
            case 19:
                return MediaStreamTrack.b(j);
            default:
                return MediaStreamTrack.a(j);
        }
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 21:
                return TLRPC.Peer.TLdeserialize(inputSerializedData, i, z);
            case 22:
                return TL_account.WebBrowserSettings.TLdeserialize(inputSerializedData, i, z);
            case 23:
                return TLRPC.MessageEntity.TLdeserialize(inputSerializedData, i, z);
            default:
                return TL_ephemeral.EphemeralMessage.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override
    public final int l(iwb iwbVar, boolean z) {
        boolean e = be6.e(262144);
        float f = 0.85f;
        if (z) {
            if (!e) {
                f = 0.76f;
            }
        } else if (e) {
            f = 0.9f;
        }
        return v2e.m(f, nwb.w0(nwb.d6, iwbVar), nwb.w0(nwb.Ol, iwbVar));
    }

    @Override
    public final Object n(q37 q37Var, p27 p27Var, int i) {
        switch (this.a) {
            case 1:
                q37Var.getClass();
                throw new ClassCastException();
            case 4:
                q37Var.getClass();
                throw new ClassCastException();
            case 6:
                q37Var.getClass();
                throw new ClassCastException();
            default:
                xsf xsfVar = q37Var.e;
                q37Var.q(p27Var);
                xsfVar.getClass();
                return rwe.c(new gia(-6));
        }
    }

    @Override
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.b(i, i2, bArr);
    }
}
