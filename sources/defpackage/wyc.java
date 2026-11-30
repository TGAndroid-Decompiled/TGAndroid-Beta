package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.WallpapersListActivity;
public final class wyc extends k99 {
    public final Context c;
    public final WallpapersListActivity d;

    public wyc(WallpapersListActivity wallpapersListActivity, Context context) {
        this.d = wallpapersListActivity;
        this.c = context;
    }

    @Override
    public final boolean D(na9 na9Var) {
        if (na9Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.a;
    }

    @Override
    public final int d(int i) {
        int i2;
        WallpapersListActivity wallpapersListActivity = this.d;
        i2 = wallpapersListActivity.uploadImageRow;
        if (i != i2 && i != wallpapersListActivity.h && i != wallpapersListActivity.b && i != wallpapersListActivity.e) {
            if (i != wallpapersListActivity.f && i != wallpapersListActivity.n) {
                return 2;
            }
            return 3;
        }
        return 0;
    }

    @Override
    public final void t(defpackage.na9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wyc.t(na9, int):void");
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View hnbVar;
        Context context = this.c;
        if (i != 0) {
            if (i != 3) {
                hnbVar = new q22(this, context, (byte) 1);
                hnbVar.setTag(-33024);
            } else {
                hnbVar = new xnb(context);
            }
        } else {
            hnbVar = new hnb(context);
        }
        return new na9(hnbVar);
    }
}
