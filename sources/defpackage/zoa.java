package defpackage;

import android.location.Address;
import android.location.Geocoder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.a;
public final class zoa implements Runnable {
    public final byte a;
    public final FrameLayout b;
    public final double c;
    public final double d;

    public zoa(FrameLayout frameLayout, double d, double d2, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = d;
        this.d = d2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                bpa bpaVar = (bpa) this.b;
                double d = this.c;
                double d2 = this.d;
                try {
                    List<Address> fromLocation = new Geocoder(a.b, ue6.D0().y).getFromLocation(d, d2, 1);
                    if (fromLocation.isEmpty()) {
                        String c = og6.c(d2, d);
                        bpaVar.L = c;
                        if (c == null) {
                            bpaVar.L = "";
                        } else {
                            bpaVar.L = "🌊 " + ((Object) bpaVar.L);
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
                        bpaVar.L = sb.toString();
                        String b = og6.b(address.getCountryCode());
                        if (b != null && yw3.g(b) != null) {
                            bpaVar.L = b + " " + ((Object) bpaVar.L);
                        }
                    }
                } catch (Exception unused) {
                }
                gl.d3(new zoa(bpaVar, d, d2, (byte) 1));
                return;
            case 1:
                bpa bpaVar2 = (bpa) this.b;
                double d3 = this.c;
                double d4 = this.d;
                bpaVar2.I = d3;
                bpaVar2.J = d4;
                bpaVar2.H = false;
                CharSequence charSequence = bpaVar2.L;
                era eraVar = bpaVar2.d;
                CharSequence m = yw3.m(charSequence, eraVar.getPaint().getFontMetricsInt(), false, null, 0);
                bpaVar2.L = m;
                eraVar.l(m, false);
                return;
            default:
                ((p52) this.b).v0(this.c, this.d);
                return;
        }
    }
}
