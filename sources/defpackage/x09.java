package defpackage;

import j$.time.LocalDate;
import j$.time.Period;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
public final class x09 {
    public final int a;
    public boolean b;
    public z09 c;
    public final boolean[] g;
    public boolean i;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList j = new ArrayList();

    public x09(int i, int i2) {
        boolean[] zArr = new boolean[2];
        this.g = zArr;
        this.a = i2;
        if (i2 <= 0) {
            zArr[0] = true;
        } else {
            ArrayList arrayList = new ArrayList();
            HashSet hashSet = new HashSet();
            String valueOf = String.valueOf(i2);
            for (int i3 = 0; i3 < valueOf.length(); i3++) {
                int charAt = valueOf.charAt(i3) - '0';
                if (charAt >= 0 && charAt <= 9) {
                    arrayList.add(Integer.valueOf(charAt));
                    hashSet.add(Integer.valueOf(charAt));
                }
            }
            ?? tLObject = new TLObject();
            String[] strArr = a19.s;
            tLObject.short_name = "FestiveFontEmoji";
            sy6.e0(i).n0(tLObject, 0, false, false, new bg7(this, hashSet, arrayList, (byte) 6));
        }
        String str = a19.s[Utilities.b.nextInt(3)];
        ?? tLObject2 = new TLObject();
        tLObject2.short_name = "EmojiAnimations";
        sy6.e0(i).n0(tLObject2, 0, false, false, new aa5(this, str, (byte) 27));
    }

    public static x09 c(int i, rzc rzcVar, x09 x09Var) {
        int i2;
        gqb gqbVar;
        if (crh.e(2) && ml0.e(rzcVar)) {
            if (rzcVar != null && (gqbVar = rzcVar.birthday) != null && (gqbVar.flags & 1) != 0) {
                i2 = Period.between(LocalDate.of(gqbVar.year, gqbVar.month, gqbVar.day), LocalDate.now()).getYears();
            } else {
                i2 = 0;
            }
            if (x09Var != null) {
                if (x09Var.a == i2) {
                    return x09Var;
                }
                x09Var.b(false);
            }
            return new x09(i, i2);
        } else if (x09Var != null) {
            x09Var.b(false);
            return null;
        } else {
            return null;
        }
    }

    public final void a() {
        if (!this.b && this.f.size() >= this.e.size()) {
            boolean[] zArr = this.g;
            int i = 0;
            if (zArr[0] && zArr[1]) {
                this.b = true;
                ArrayList arrayList = this.h;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((Runnable) obj).run();
                }
                arrayList.clear();
            }
        }
    }

    public final void b(boolean z) {
        if (!z && !this.j.isEmpty()) {
            this.i = true;
            return;
        }
        this.h.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i < arrayList.size()) {
                ((z09) arrayList.get(i)).J();
                i++;
            } else {
                arrayList.clear();
                return;
            }
        }
    }
}
