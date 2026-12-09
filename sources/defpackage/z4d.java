package defpackage;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import org.telegram.ui.WallpapersListActivity;
public final class z4d implements ve9 {
    public final byte a;
    public final Object b;

    public z4d(Object obj, byte b) {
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
                j5d j5dVar = (j5d) obj;
                String M0 = kh6.M0(2131753723, null);
                StringBuilder l = k10.l(M0, " ");
                String[] strArr = WallpapersListActivity.k0;
                l.append(kh6.M0(WallpapersListActivity.l0[i], strArr[i]));
                SpannableString spannableString = new SpannableString(l.toString());
                spannableString.setSpan(new ForegroundColorSpan(nwb.x0(null, nwb.B8, false)), M0.length(), spannableString.length(), 33);
                WallpapersListActivity wallpapersListActivity = j5dVar.F;
                wallpapersListActivity.K.setSearchFieldCaption(spannableString);
                wallpapersListActivity.K.setSearchFieldHint(null);
                wallpapersListActivity.K.P("", true);
                j5dVar.n = strArr[i];
                j5dVar.E("", true);
                return;
        }
    }
}
