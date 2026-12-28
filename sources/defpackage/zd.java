package defpackage;

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
public final class zd extends Handler {
    public final byte a = 0;
    public WeakReference b;

    public zd(eh9 eh9Var) {
        this.b = new WeakReference(eh9Var);
    }

    @Override
    public final void handleMessage(Message message) {
        j17 j17Var;
        j17 j17Var2;
        d27 d27Var;
        switch (this.a) {
            case 0:
                int i = message.what;
                if (i != -3 && i != -2 && i != -1) {
                    if (i == 1) {
                        ((DialogInterface) message.obj).dismiss();
                        return;
                    }
                    return;
                }
                ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) this.b.get(), message.what);
                return;
            default:
                eh9 eh9Var = (eh9) this.b.get();
                if (eh9Var != null) {
                    SparseArray sparseArray = eh9Var.n;
                    kh9 kh9Var = eh9Var.r;
                    ArrayList arrayList = kh9Var.w;
                    int i2 = message.what;
                    int i3 = message.arg1;
                    int i4 = message.arg2;
                    Object obj = message.obj;
                    Bundle peekData = message.peekData();
                    int i5 = 0;
                    String str = null;
                    fh9 fh9Var = null;
                    fh9 fh9Var2 = null;
                    switch (i2) {
                        case 0:
                            if (i3 == eh9Var.h) {
                                eh9Var.h = 0;
                                if (kh9Var.H == eh9Var) {
                                    kh9Var.q();
                                }
                            }
                            if (((hh9) sparseArray.get(i3)) != null) {
                                sparseArray.remove(i3);
                                hh9.a(null, null);
                                return;
                            }
                            return;
                        case 1:
                            return;
                        case 2:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle = (Bundle) obj;
                                if (eh9Var.f == 0 && i3 == eh9Var.h && i4 >= 1) {
                                    eh9Var.h = 0;
                                    eh9Var.f = i4;
                                    ys4 a = ys4.a(bundle);
                                    if (kh9Var.H == eh9Var) {
                                        kh9Var.g(a);
                                    }
                                    if (kh9Var.H == eh9Var) {
                                        kh9Var.I = true;
                                        int size = arrayList.size();
                                        while (i5 < size) {
                                            ((fh9) arrayList.get(i5)).b(kh9Var.H);
                                            i5++;
                                        }
                                        l17 l17Var = (l17) kh9Var.h;
                                        if (l17Var != null) {
                                            eh9 eh9Var2 = kh9Var.H;
                                            int i6 = eh9Var2.d;
                                            eh9Var2.d = i6 + 1;
                                            eh9Var2.b(10, i6, 0, l17Var.a, null);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 3:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle2 = (Bundle) obj;
                                hh9 hh9Var = (hh9) sparseArray.get(i3);
                                if (hh9Var != null) {
                                    sparseArray.remove(i3);
                                    hh9Var.b(bundle2);
                                    return;
                                }
                            }
                            break;
                        case 4:
                            if (obj == null || (obj instanceof Bundle)) {
                                if (peekData != null) {
                                    str = peekData.getString("error");
                                }
                                Bundle bundle3 = (Bundle) obj;
                                if (((hh9) sparseArray.get(i3)) != null) {
                                    sparseArray.remove(i3);
                                    hh9.a(str, bundle3);
                                    return;
                                }
                            }
                            break;
                        case 5:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle4 = (Bundle) obj;
                                if (eh9Var.f != 0) {
                                    ys4 a2 = ys4.a(bundle4);
                                    if (kh9Var.H == eh9Var) {
                                        kh9Var.g(a2);
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 6:
                            if (obj instanceof Bundle) {
                                Bundle bundle5 = (Bundle) obj;
                                hh9 hh9Var2 = (hh9) sparseArray.get(i3);
                                if (bundle5.containsKey("routeId")) {
                                    sparseArray.remove(i3);
                                    hh9Var2.b(bundle5);
                                    break;
                                } else {
                                    hh9Var2.getClass();
                                    hh9.a("DynamicGroupRouteController is created without valid route id.", bundle5);
                                    break;
                                }
                            } else {
                                Log.w("MediaRouteProviderProxy", "No further information on the dynamic group controller");
                                break;
                            }
                        case 7:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle6 = (Bundle) obj;
                                if (eh9Var.f != 0) {
                                    Bundle bundle7 = (Bundle) bundle6.getParcelable("groupRoute");
                                    if (bundle7 != null) {
                                        j17Var = new j17(bundle7);
                                    } else {
                                        j17Var = null;
                                    }
                                    ArrayList parcelableArrayList = bundle6.getParcelableArrayList("dynamicRoutes");
                                    ArrayList arrayList2 = new ArrayList();
                                    int size2 = parcelableArrayList.size();
                                    int i7 = 0;
                                    while (i7 < size2) {
                                        Object obj2 = parcelableArrayList.get(i7);
                                        i7++;
                                        Bundle bundle8 = (Bundle) obj2;
                                        if (bundle8 == null) {
                                            d27Var = null;
                                        } else {
                                            Bundle bundle9 = bundle8.getBundle("mrDescriptor");
                                            if (bundle9 != null) {
                                                j17Var2 = new j17(bundle9);
                                            } else {
                                                j17Var2 = null;
                                            }
                                            d27Var = new d27(j17Var2, bundle8.getInt("selectionState", 1), bundle8.getBoolean("isUnselectable", false), bundle8.getBoolean("isGroupable", false), bundle8.getBoolean("isTransferable", false));
                                        }
                                        arrayList2.add(d27Var);
                                    }
                                    if (kh9Var.H == eh9Var) {
                                        int size3 = arrayList.size();
                                        while (true) {
                                            if (i5 < size3) {
                                                Object obj3 = arrayList.get(i5);
                                                i5++;
                                                fh9 fh9Var3 = (fh9) obj3;
                                                if (fh9Var3.a() == i4) {
                                                    fh9Var2 = fh9Var3;
                                                }
                                            }
                                        }
                                        if (fh9Var2 instanceof ih9) {
                                            ((ih9) fh9Var2).l(j17Var, arrayList2);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 8:
                            if (kh9Var.H == eh9Var) {
                                int size4 = arrayList.size();
                                while (true) {
                                    if (i5 < size4) {
                                        Object obj4 = arrayList.get(i5);
                                        i5++;
                                        fh9 fh9Var4 = (fh9) obj4;
                                        if (fh9Var4.a() == i4) {
                                            fh9Var = fh9Var4;
                                        }
                                    }
                                }
                                tb9 tb9Var = kh9Var.J;
                                if (tb9Var != null && (fh9Var instanceof f27)) {
                                    f27 f27Var = (f27) fh9Var;
                                    m75 m75Var = (m75) ((ii3) tb9Var.b).c;
                                    if (m75Var.e == f27Var) {
                                        m75Var.i(m75Var.c(), 2);
                                    }
                                }
                                arrayList.remove(fh9Var);
                                fh9Var.c();
                                kh9Var.r();
                                break;
                            }
                            break;
                    }
                    int i8 = kh9.K;
                    return;
                }
                return;
        }
    }

    public zd() {
    }
}
