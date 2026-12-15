package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import j$.util.Objects;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.messenger.a;
public final class y03 extends yf9 {
    public final Context r;
    public final HashMap s = new HashMap();
    public final ArrayList w = new ArrayList();
    public final b13 x;

    public y03(b13 b13Var, Context context, ArrayList arrayList, boolean z) {
        Comparator waVar;
        Locale locale;
        this.x = b13Var;
        this.r = context;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                x03 x03Var = (x03) arrayList.get(i);
                String upperCase = x03Var.a.substring(0, 1).toUpperCase();
                ArrayList arrayList2 = (ArrayList) this.s.get(upperCase);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    this.s.put(upperCase, arrayList2);
                    this.w.add(upperCase);
                }
                arrayList2.add(x03Var);
            }
        } else {
            try {
                InputStream open = a.b.getResources().getAssets().open("countries.txt");
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(open));
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    String[] split = readLine.split(";");
                    ?? obj = new Object();
                    obj.a = split[2];
                    obj.c = split[0];
                    String str = split[1];
                    obj.d = str;
                    if (!str.equals("FT") || !z) {
                        String upperCase2 = obj.a.substring(0, 1).toUpperCase();
                        ArrayList arrayList3 = (ArrayList) this.s.get(upperCase2);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            this.s.put(upperCase2, arrayList3);
                            this.w.add(upperCase2);
                        }
                        arrayList3.add(obj);
                    }
                }
                bufferedReader.close();
                open.close();
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
        if (Build.VERSION.SDK_INT >= 24) {
            if (hi6.D0().y != null) {
                locale = hi6.D0().y;
            } else {
                locale = Locale.getDefault();
            }
            Collator collator = Collator.getInstance(locale);
            Objects.requireNonNull(collator);
            waVar = new to0(collator, (byte) 0);
        } else {
            waVar = new wa((byte) 9);
        }
        Collections.sort(this.w, waVar);
        for (ArrayList arrayList4 : this.s.values()) {
            Collections.sort(arrayList4, new uo0(waVar, (byte) 2));
        }
    }

    @Override
    public final String F(int i) {
        int S = S(i);
        ArrayList arrayList = this.w;
        if (S == -1) {
            S = arrayList.size() - 1;
        }
        return (String) arrayList.get(S);
    }

    @Override
    public final void G(dg9 dg9Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        ArrayList arrayList = this.w;
        int size = ((ArrayList) this.s.get(arrayList.get(i))).size();
        if (i != arrayList.size() - 1) {
            return size + 1;
        }
        return size;
    }

    @Override
    public final int P(int i, int i2) {
        if (i2 < ((ArrayList) this.s.get(this.w.get(i))).size()) {
            return 0;
        }
        return 1;
    }

    @Override
    public final int R() {
        return this.w.size();
    }

    @Override
    public final View T(int i, View view) {
        return null;
    }

    @Override
    public final boolean V(int i, int i2, eh9 eh9Var) {
        if (i2 < ((ArrayList) this.s.get(this.w.get(i))).size()) {
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, eh9 eh9Var) {
        if (eh9Var.f == 0) {
            x03 x03Var = (x03) ((ArrayList) this.s.get(this.w.get(i))).get(i2);
            uwb uwbVar = (uwb) eh9Var.a;
            String str = null;
            CharSequence m = qy3.m(b13.b0(x03Var), uwbVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
            if (this.x.h) {
                str = "+" + x03Var.c;
            }
            uwbVar.c(m, str, false, false);
        }
    }

    @Override
    public final x03 O(int i, int i2) {
        if (i >= 0) {
            ArrayList arrayList = this.w;
            if (i < arrayList.size()) {
                ArrayList arrayList2 = (ArrayList) this.s.get(arrayList.get(i));
                if (i2 >= 0 && i2 < arrayList2.size()) {
                    return (x03) arrayList2.get(i2);
                }
            }
        }
        return null;
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        View a0;
        Context context = this.r;
        if (i != 0) {
            a0 = new gs3(context, null);
            a0.setPadding(bm.M(24.0f), bm.M(8.0f), bm.M(24.0f), bm.M(8.0f));
        } else {
            a0 = b13.a0(context);
        }
        return new eh9(a0);
    }
}
