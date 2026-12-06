package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class y33 implements RequestDelegate {
    public final byte a;
    public final a43 b;
    public final g61 c;

    public y33(a43 a43Var, g61 g61Var, byte b) {
        this.a = b;
        this.b = a43Var;
        this.c = g61Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final g61 g61Var = this.c;
        final a43 a43Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        g61 g61Var2 = g61Var;
                        a43 a43Var2 = a43Var;
                        switch (b2) {
                            case 0:
                                g61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    a43Var2.S1 = groupcallstreamrtmpurl.url;
                                    a43Var2.T1 = groupcallstreamrtmpurl.key;
                                    a43Var2.U1 = new SpannableStringBuilder(a43Var2.T1);
                                    a43Var2.V1.O(true);
                                    return;
                                }
                                return;
                            default:
                                g61Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    a43Var2.S1 = groupcallstreamrtmpurl2.url;
                                    a43Var2.T1 = groupcallstreamrtmpurl2.key;
                                    a43Var2.U1 = new SpannableStringBuilder(a43Var2.T1);
                                    a43Var2.V1.O(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        g61 g61Var2 = g61Var;
                        a43 a43Var2 = a43Var;
                        switch (b2) {
                            case 0:
                                g61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    a43Var2.S1 = groupcallstreamrtmpurl.url;
                                    a43Var2.T1 = groupcallstreamrtmpurl.key;
                                    a43Var2.U1 = new SpannableStringBuilder(a43Var2.T1);
                                    a43Var2.V1.O(true);
                                    return;
                                }
                                return;
                            default:
                                g61Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    a43Var2.S1 = groupcallstreamrtmpurl2.url;
                                    a43Var2.T1 = groupcallstreamrtmpurl2.key;
                                    a43Var2.U1 = new SpannableStringBuilder(a43Var2.T1);
                                    a43Var2.V1.O(true);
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
