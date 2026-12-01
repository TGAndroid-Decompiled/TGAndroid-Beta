package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.ui.ActionBar.e;
public final class ye implements ed {
    public final byte a;
    public final String b;
    public final e c;

    public ye(byte b, String str, e eVar) {
        this.a = b;
        this.b = str;
        this.c = eVar;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        e eVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
                    intent.putExtra("sms_body", pw2.r(eVar.getCurrentAccount()).s(1));
                    eVar.getParentActivity().startActivityForResult(intent, 500);
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            default:
                try {
                    eVar.getParentActivity().startActivityForResult(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + str)), 500);
                    return;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return;
                }
        }
    }
}
