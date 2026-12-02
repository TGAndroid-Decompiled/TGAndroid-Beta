package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import java.util.ArrayList;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
public final class xb0 extends ky0 {
    public final byte h1 = 1;
    public e i1;

    public xb0(lc0 lc0Var, Activity activity) {
        super(activity, true);
        this.i1 = lc0Var;
    }

    @Override
    public final boolean A() {
        switch (this.h1) {
            case 1:
                return false;
            default:
                return super.A();
        }
    }

    @Override
    public final void E() {
        switch (this.h1) {
            case 0:
                super.E();
                lc0 lc0Var = (lc0) this.i1;
                ol.W2(lc0Var.getParentActivity(), lc0Var.getClassGuid());
                lc0Var.T = null;
                return;
            default:
                super.E();
                return;
        }
    }

    @Override
    public final void dismiss() {
        switch (this.h1) {
            case 0:
                super.dismiss();
                lc0 lc0Var = (lc0) this.i1;
                lc0Var.K.G1(lc0Var.Z);
                lc0Var.f = true;
                lc0Var.fragmentView.invalidate();
                lc0Var.e.animate().setListener(new h0(this, (byte) 17)).alpha(0.0f).setDuration(200L).start();
                return;
            default:
                super.dismiss();
                FilesMigrationService.e = null;
                return;
        }
    }

    public final void y0() {
        boolean z;
        Activity parentActivity = ((rl3) this.i1).getParentActivity();
        boolean z2 = false;
        if (parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            z = true;
        } else {
            z = false;
        }
        int i = Build.VERSION.SDK_INT;
        if ((i >= 33 && parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && parentActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0 && parentActivity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0) || (i < 33 && parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0)) {
            z2 = true;
        }
        if (z2 && z) {
            boolean z3 = FilesMigrationService.c;
            a.b.startService(new Intent(a.b, FilesMigrationService.class));
            dismiss();
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (!z2) {
            if (i >= 33) {
                arrayList.add("android.permission.READ_MEDIA_IMAGES");
                arrayList.add("android.permission.READ_MEDIA_VIDEO");
                arrayList.add("android.permission.READ_MEDIA_AUDIO");
            } else {
                arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
            }
        }
        if (!z) {
            arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        parentActivity.requestPermissions((String[]) arrayList.toArray(new String[arrayList.size()]), 4);
    }

    @Override
    public final boolean z() {
        switch (this.h1) {
            case 1:
                return false;
            default:
                return super.z();
        }
    }

    public xb0(Context context, boolean z) {
        super(context, z);
    }
}
