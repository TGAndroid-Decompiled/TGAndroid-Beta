package defpackage;

import android.location.Address;
import android.location.Geocoder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.a;
public final class yoa implements Runnable {
    public final byte a;
    public final FrameLayout b;
    public final double c;
    public final double d;

    public yoa(FrameLayout frameLayout, double d, double d2, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = d;
        this.d = d2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                apa apaVar = (apa) this.b;
                double d = this.c;
                double d2 = this.d;
                try {
                    List<Address> fromLocation = new Geocoder(a.b, ve6.D0().y).getFromLocation(d, d2, 1);
                    if (fromLocation.isEmpty()) {
                        String c = pg6.c(d2, d);
                        apaVar.L = c;
                        if (c == null) {
                            apaVar.L = "";
                        } else {
                            apaVar.L = "🌊 " + ((Object) apaVar.L);
                        }
                    } else {
                        Address address = fromLocation.get(0);
                        StringBuilder sb = new StringBuilder();
                        HashSet hashSet = new HashSet();
                        hashSet.add(address.getSubAdminArea());
                        hashSet.add(address.getAdminArea());
                        hashSet.add(address.getLocality());
                        hashSet.add(address.getCountryName());
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            String str = (String) it.next();
                            if (!TextUtils.isEmpty(str)) {
                                if (sb.length() > 0) {
                                    sb.append(", ");
                                }
                                sb.append(str);
                            }
                        }
                        apaVar.L = sb.toString();
                        String b = pg6.b(address.getCountryCode());
                        if (b != null && zw3.g(b) != null) {
                            apaVar.L = b + " " + ((Object) apaVar.L);
                        }
                    }
                } catch (Exception unused) {
                }
                gl.d3(new yoa(apaVar, d, d2, (byte) 1));
                return;
            case 1:
                apa apaVar2 = (apa) this.b;
                double d3 = this.c;
                double d4 = this.d;
                apaVar2.I = d3;
                apaVar2.J = d4;
                apaVar2.H = false;
                CharSequence charSequence = apaVar2.L;
                dra draVar = apaVar2.d;
                CharSequence m = zw3.m(charSequence, draVar.getPaint().getFontMetricsInt(), false, null, 0);
                apaVar2.L = m;
                draVar.l(m, false);
                return;
            default:
                ((p52) this.b).v0(this.c, this.d);
                return;
        }
    }
}
