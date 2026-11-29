package defpackage;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import org.telegram.ui.WallpapersListActivity;
public final class wyc implements i99 {
    public final byte a;
    public final Object b;

    public wyc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void d(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((WallpapersListActivity) obj).D0(i);
                return;
            default:
                izc izcVar = (izc) obj;
                String M0 = nd6.M0(2131753699, null);
                StringBuilder l = b10.l(M0, " ");
                String[] strArr = WallpapersListActivity.k0;
                l.append(nd6.M0(WallpapersListActivity.l0[i], strArr[i]));
                SpannableString spannableString = new SpannableString(l.toString());
                spannableString.setSpan(new ForegroundColorSpan(brb.w0(null, brb.B8, false)), M0.length(), spannableString.length(), 33);
                WallpapersListActivity wallpapersListActivity = izcVar.F;
                wallpapersListActivity.K.setSearchFieldCaption(spannableString);
                wallpapersListActivity.K.setSearchFieldHint(null);
                wallpapersListActivity.K.P("", true);
                izcVar.n = strArr[i];
                izcVar.E("", true);
                return;
        }
    }
}
