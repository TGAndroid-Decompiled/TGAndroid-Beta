package defpackage;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import org.telegram.ui.WallpapersListActivity;
public final class w6d implements uf9 {
    public final byte a;
    public final Object b;

    public w6d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void c(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((WallpapersListActivity) obj).E0(i);
                return;
            default:
                g7d g7dVar = (g7d) obj;
                String M0 = ki6.M0(2131753724, null);
                StringBuilder m = o40.m(M0, " ");
                String[] strArr = WallpapersListActivity.k0;
                m.append(ki6.M0(WallpapersListActivity.l0[i], strArr[i]));
                SpannableString spannableString = new SpannableString(m.toString());
                spannableString.setSpan(new ForegroundColorSpan(gyb.v0(null, gyb.v8, false)), M0.length(), spannableString.length(), 33);
                WallpapersListActivity wallpapersListActivity = g7dVar.F;
                wallpapersListActivity.K.setSearchFieldCaption(spannableString);
                wallpapersListActivity.K.setSearchFieldHint(null);
                wallpapersListActivity.K.P("", true);
                g7dVar.n = strArr[i];
                g7dVar.E("", true);
                return;
        }
    }
}
