package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
public abstract class w6i {
    public static int a(z77 z77Var) {
        mfc mfcVar;
        long E0;
        int i;
        int i2 = 0;
        if (z77Var.D == 17) {
            fac facVar = z77Var.k;
            int i3 = z77Var.K1;
            mfc s1 = z77.s1(facVar);
            if (hgc.class.isInstance(s1)) {
                mfcVar = (mfc) hgc.class.cast(s1);
            } else {
                mfcVar = null;
            }
            hgc hgcVar = (hgc) mfcVar;
            if (hgcVar != null) {
                soc socVar = hgcVar.poll;
                if (socVar.closed) {
                    i2 = 8;
                }
                if (socVar.subscribers_only) {
                    jfc jfcVar = facVar.fwd_from;
                    if (jfcVar != null) {
                        E0 = nth.n(jfcVar.from_id);
                    } else {
                        E0 = z77.E0(z77Var.k);
                    }
                    iqb O0 = gg7.w1(i3).O0(Long.valueOf(-E0));
                    if (O0 != null) {
                        if (O0.left || O0.kicked) {
                            i2 |= 1;
                        }
                        jfc jfcVar2 = facVar.fwd_from;
                        if (jfcVar2 != null) {
                            i = jfcVar2.date;
                        } else {
                            i = facVar.date;
                        }
                        if (i - O0.date < 86400) {
                            i2 |= 2;
                        }
                    }
                }
                ArrayList<String> arrayList = hgcVar.poll.countries_iso2;
                if (arrayList != null && !arrayList.isEmpty()) {
                    if (!hgcVar.poll.countries_iso2.contains((String) gg7.w1(i3).r4.g0.g)) {
                        return i2 | 4;
                    }
                    return i2;
                }
                return i2;
            }
        }
        return 0;
    }

    public static SpannableStringBuilder b(int i, z77 z77Var) {
        mfc mfcVar;
        long E0;
        int i2;
        int i3;
        if (z77Var.D == 17) {
            fac facVar = z77Var.k;
            int i4 = z77Var.K1;
            mfc s1 = z77.s1(facVar);
            if (hgc.class.isInstance(s1)) {
                mfcVar = (mfc) hgc.class.cast(s1);
            } else {
                mfcVar = null;
            }
            hgc hgcVar = (hgc) mfcVar;
            if (hgcVar != null) {
                if (o3h.a(i, 4)) {
                    ArrayList arrayList = new ArrayList(hgcVar.poll.countries_iso2.size());
                    ArrayList<String> arrayList2 = hgcVar.poll.countries_iso2;
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size) {
                        String str = arrayList2.get(i5);
                        i5++;
                        String str2 = str;
                        String i0 = rf6.i0(2131750439, str2);
                        if (!TextUtils.isEmpty(i0)) {
                            str2 = i0;
                        }
                        arrayList.add(str2);
                    }
                    boolean z = hgcVar.poll.subscribers_only;
                    if (arrayList.size() == 1) {
                        if (z) {
                            i3 = 2131746648;
                        } else {
                            i3 = 2131746645;
                        }
                        return pm.X2(rf6.a0(null, null, i3, arrayList.get(0)));
                    }
                    StringBuffer stringBuffer = new StringBuffer();
                    for (int i6 = 0; i6 < arrayList.size() - 1; i6++) {
                        if (stringBuffer.length() > 0) {
                            stringBuffer.append(", ");
                        }
                        stringBuffer.append((String) arrayList.get(i6));
                    }
                    if (z) {
                        i2 = 2131746647;
                    } else {
                        i2 = 2131746644;
                    }
                    return pm.X2(rf6.a0(null, null, i2, stringBuffer, c50.g(1, arrayList)));
                } else if (o3h.a(i, 1)) {
                    jfc jfcVar = facVar.fwd_from;
                    if (jfcVar != null) {
                        E0 = nth.n(jfcVar.from_id);
                    } else {
                        E0 = z77.E0(z77Var.k);
                    }
                    return pm.X2(rf6.a0(null, null, 2131746649, nth.t(gg7.w1(i4).O0(Long.valueOf(-E0)))));
                } else if (o3h.a(i, 2)) {
                    return pm.X2(rf6.M0(2131746646, null));
                }
            }
        }
        return null;
    }
}
