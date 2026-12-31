package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
public final class w81 extends r81 {
    public final ArrayList n;
    public final e91 r;

    public w81(e91 e91Var) {
        super(e91Var, 2);
        this.r = e91Var;
        this.n = new ArrayList();
    }

    @Override
    public final void F() {
        boolean z;
        super.F();
        ArrayList arrayList = this.n;
        arrayList.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.e;
            if (i < arrayList2.size()) {
                String path = ((x81) arrayList2.get(i)).d.a.getPath();
                if (((x81) arrayList2.get(i)).d.d == 1) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(new ds6(0, path, 0, z, 0, 0));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        boolean z;
        boolean z2;
        String name;
        String str;
        float f;
        View view = rc9Var.a;
        v81 v81Var = (v81) view;
        qia qiaVar = (qia) v81Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        k81 k81Var = ((x81) arrayList.get(i)).d;
        if (k81Var == view.getTag()) {
            z = true;
        } else {
            z = false;
        }
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        view.setTag(k81Var);
        File file = k81Var.a;
        long lastModified = file.lastModified();
        String str2 = null;
        if (k81Var.h == 5) {
            name = rf6.M0(2131753894, null);
        } else {
            name = file.getName();
        }
        String str3 = name;
        String s = rf6.s(lastModified / 1000, true);
        String name2 = file.getName();
        Pattern pattern = Utilities.a;
        int lastIndexOf = name2.lastIndexOf(46);
        if (lastIndexOf != -1) {
            str = name2.substring(lastIndexOf + 1);
        } else {
            str = null;
        }
        if (str != null) {
            str2 = str.toUpperCase();
        }
        qiaVar.d(str3, s, str2, null, 0, z2);
        if (!z) {
            qiaVar.setPhoto(file.getPath());
        }
        wf0 imageView = qiaVar.getImageView();
        if (k81Var.h == 5) {
            f = 20.0f;
        } else {
            f = 4.0f;
        }
        imageView.setRoundRadius(pm.M(f));
        v81Var.d = z2;
        v81Var.c.setText(pm.j0(k81Var.c, false, false));
        v81Var.a.a(this.r.h.j.contains(k81Var), z);
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        v81 v81Var = new v81(this, viewGroup.getContext(), (byte) 0);
        v81Var.e = (byte) 2;
        v81Var.b.addView(new qia(3, null, viewGroup.getContext()));
        return new rc9(v81Var);
    }
}
