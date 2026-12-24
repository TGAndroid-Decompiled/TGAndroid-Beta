package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
public final class y81 extends s81 {
    public final ArrayList n;
    public final g91 r;

    public y81(g91 g91Var) {
        super(g91Var, 2);
        this.r = g91Var;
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
                String path = ((z81) arrayList2.get(i)).d.a.getPath();
                if (((z81) arrayList2.get(i)).d.d == 1) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(new xv6(0, path, 0, z, 0, 0));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        boolean z;
        boolean z2;
        String name;
        String str;
        float f;
        View view = cj9Var.a;
        x81 x81Var = (x81) view;
        jqa jqaVar = (jqa) x81Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        l81 l81Var = ((z81) arrayList.get(i)).d;
        if (l81Var == view.getTag()) {
            z = true;
        } else {
            z = false;
        }
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        view.setTag(l81Var);
        File file = l81Var.a;
        long lastModified = file.lastModified();
        String str2 = null;
        if (l81Var.h == 5) {
            name = wi6.M0(2131753926, null);
        } else {
            name = file.getName();
        }
        String str3 = name;
        String s = wi6.s(lastModified / 1000, true);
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
        jqaVar.d(str3, s, str2, null, 0, z2);
        if (!z) {
            jqaVar.setPhoto(file.getPath());
        }
        mf0 imageView = jqaVar.getImageView();
        if (l81Var.h == 5) {
            f = 20.0f;
        } else {
            f = 4.0f;
        }
        imageView.setRoundRadius(bm.M(f));
        x81Var.d = z2;
        x81Var.c.setText(bm.j0(l81Var.c, false, false));
        x81Var.a.a(this.r.h.j.contains(l81Var), z);
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        x81 x81Var = new x81(this, viewGroup.getContext(), (byte) 0);
        x81Var.e = (byte) 2;
        x81Var.b.addView(new jqa(3, null, viewGroup.getContext()));
        return new cj9(x81Var);
    }
}
