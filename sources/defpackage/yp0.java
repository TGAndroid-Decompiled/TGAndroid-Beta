package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;
public final class yp0 extends e {
    public mhc a;
    public final ArrayList b;
    public final HashMap c;

    public yp0() {
        super(null);
        this.b = new ArrayList();
        this.c = new HashMap();
    }

    public final void Z(ArrayList arrayList) {
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.b;
            if (i < arrayList2.size()) {
                wp0 wp0Var = (wp0) arrayList2.get(i);
                HashMap hashMap = this.c;
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) hashMap.get(wp0Var);
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) "a   ");
                    jd0 jd0Var = new jd0(24.0f, this.currentAccount, null);
                    jd0Var.e(wp0Var.a);
                    spannableStringBuilder.setSpan(jd0Var, 0, 1, 33);
                    spannableStringBuilder.append((CharSequence) ijc.r(wp0Var.a));
                    hashMap.put(wp0Var, spannableStringBuilder);
                }
                yfc i2 = yfc.i(i, spannableStringBuilder);
                i2.M(!wp0Var.b);
                arrayList.add(i2);
                i++;
            } else {
                arrayList.add(yfc.D(fg6.M0(2131746538, null)));
                return;
            }
        }
    }

    public final void a0(yfc yfcVar) {
        int i;
        hhc hhcVar;
        if (yfcVar.a == 4 && (i = yfcVar.d) >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                wp0 wp0Var = (wp0) arrayList.get(yfcVar.d);
                wp0Var.b = !wp0Var.b;
                Activity parentActivity = getParentActivity();
                int i2 = this.currentAccount;
                long j = wp0Var.a.id;
                boolean z = wp0Var.b;
                WeakHashMap weakHashMap = xp0.k;
                SharedPreferences sharedPreferences = parentActivity.getSharedPreferences("2botbiometry_" + i2, 0);
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putBoolean(j + "_disabled", z);
                if (!z && sharedPreferences.getString(String.valueOf(j), null) == null) {
                    edit.putString(String.valueOf(j), "");
                }
                edit.apply();
                mhc mhcVar = this.a;
                if (mhcVar != null && (hhcVar = mhcVar.h3) != null) {
                    hhcVar.O(true);
                }
            }
        }
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonDrawable(new je0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(fg6.M0(2131746540, null));
        this.actionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 8));
        FrameLayout frameLayout = new FrameLayout(context);
        qwb.h(svb.a7, this.resourceProvider, frameLayout);
        mhc mhcVar = new mhc(this, new c(this, (byte) 15), new wh0(this, (byte) 8), new un0(this, (byte) 3));
        this.a = mhcVar;
        frameLayout.addView(mhcVar, n0f.e(-1, -1, 119));
        xp0.c(getParentActivity(), this.currentAccount, new og2(this, (byte) 7));
        this.fragmentView = frameLayout;
        return frameLayout;
    }
}
