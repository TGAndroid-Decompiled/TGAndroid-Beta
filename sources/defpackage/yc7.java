package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class yc7 implements fkc {
    public final byte a;
    public final qh7 b;

    public yc7(qh7 qh7Var, byte b) {
        this.a = b;
        this.b = qh7Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        qh7 qh7Var = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                ul.e3(new id7(qh7Var, (TL_account.TL_webBrowserSettings) obj2, (byte) 1));
                return;
            case 1:
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    qh7Var.f5((TL_account.TL_webBrowserSettings) webBrowserSettings);
                    return;
                }
                return;
            case 2:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    qh7Var.Z3(updates, false);
                }
                ul.e3(new ed7(qh7Var, (byte) 29));
                return;
            case 3:
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates2 != null) {
                    qh7Var.Z3(updates2, false);
                }
                ul.e3(new ef7(qh7Var, (byte) 2));
                return;
            case 4:
                TL_account.WebBrowserSettings webBrowserSettings2 = (TL_account.WebBrowserSettings) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (webBrowserSettings2 instanceof TL_account.TL_webBrowserSettings) {
                    qh7Var.f5((TL_account.TL_webBrowserSettings) webBrowserSettings2);
                    return;
                }
                return;
            case 5:
                TLRPC.EmojiGameInfo emojiGameInfo = (TLRPC.EmojiGameInfo) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (emojiGameInfo != null) {
                    qh7Var.q5 = emojiGameInfo;
                }
                ArrayList arrayList = qh7Var.p5;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ((mkc) obj3).a(Boolean.valueOf(qh7Var.q5 instanceof TLRPC.TL_emojiGameDiceInfo));
                }
                qh7Var.p5 = null;
                return;
            default:
                TLRPC.Updates updates3 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (updates3 != null) {
                    qh7Var.Z3(updates3, false);
                    return;
                }
                return;
        }
    }
}
