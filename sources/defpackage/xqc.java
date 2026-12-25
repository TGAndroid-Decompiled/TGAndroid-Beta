package defpackage;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.WallpapersListActivity;
public final class xqc implements in9 {
    public final byte a;
    public final Object b;

    public xqc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void d(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((TwoStepVerificationActivity) obj).r0(i);
                return;
            case 1:
                ((WallpapersListActivity) obj).L0(i);
                return;
            default:
                tid tidVar = (tid) obj;
                String M0 = uo6.M0(2131753692, null);
                StringBuilder l = y50.l(M0, " ");
                String[] strArr = WallpapersListActivity.n0;
                l.append(uo6.M0(WallpapersListActivity.o0[i], strArr[i]));
                SpannableString spannableString = new SpannableString(l.toString());
                spannableString.setSpan(new ForegroundColorSpan(d7c.v0(null, d7c.v8, false)), M0.length(), spannableString.length(), 33);
                WallpapersListActivity wallpapersListActivity = tidVar.I;
                wallpapersListActivity.N.setSearchFieldCaption(spannableString);
                wallpapersListActivity.N.setSearchFieldHint(null);
                wallpapersListActivity.N.P("", true);
                tidVar.n = strArr[i];
                tidVar.E("", true);
                return;
        }
    }
}
