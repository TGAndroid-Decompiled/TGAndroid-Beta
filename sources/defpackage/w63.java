package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class w63 implements RequestDelegate {
    public final byte a;
    public final y63 b;
    public final f81 c;

    public w63(y63 y63Var, f81 f81Var, byte b) {
        this.a = b;
        this.b = y63Var;
        this.c = f81Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final f81 f81Var = this.c;
        final y63 y63Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        f81 f81Var2 = f81Var;
                        y63 y63Var2 = y63Var;
                        switch (b2) {
                            case 0:
                                f81Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    y63Var2.V1 = groupcallstreamrtmpurl.url;
                                    y63Var2.W1 = groupcallstreamrtmpurl.key;
                                    y63Var2.X1 = new SpannableStringBuilder(y63Var2.W1);
                                    y63Var2.Y1.O(true);
                                    return;
                                }
                                return;
                            default:
                                f81Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    y63Var2.V1 = groupcallstreamrtmpurl2.url;
                                    y63Var2.W1 = groupcallstreamrtmpurl2.key;
                                    y63Var2.X1 = new SpannableStringBuilder(y63Var2.W1);
                                    y63Var2.Y1.O(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        f81 f81Var2 = f81Var;
                        y63 y63Var2 = y63Var;
                        switch (b2) {
                            case 0:
                                f81Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    y63Var2.V1 = groupcallstreamrtmpurl.url;
                                    y63Var2.W1 = groupcallstreamrtmpurl.key;
                                    y63Var2.X1 = new SpannableStringBuilder(y63Var2.W1);
                                    y63Var2.Y1.O(true);
                                    return;
                                }
                                return;
                            default:
                                f81Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    y63Var2.V1 = groupcallstreamrtmpurl2.url;
                                    y63Var2.W1 = groupcallstreamrtmpurl2.key;
                                    y63Var2.X1 = new SpannableStringBuilder(y63Var2.W1);
                                    y63Var2.Y1.O(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
        }
    }
}
