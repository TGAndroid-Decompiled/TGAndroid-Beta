package defpackage;

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
public final class yc extends Handler {
    public final byte a = 0;
    public WeakReference b;

    public yc(ie9 ie9Var) {
        this.b = new WeakReference(ie9Var);
    }

    @Override
    public final void handleMessage(Message message) {
        az6 az6Var;
        az6 az6Var2;
        uz6 uz6Var;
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
                ie9 ie9Var = (ie9) this.b.get();
                if (ie9Var != null) {
                    SparseArray sparseArray = ie9Var.n;
                    oe9 oe9Var = ie9Var.r;
                    ArrayList arrayList = oe9Var.w;
                    int i2 = message.what;
                    int i3 = message.arg1;
                    int i4 = message.arg2;
                    Object obj = message.obj;
                    Bundle peekData = message.peekData();
                    int i5 = 0;
                    String str = null;
                    je9 je9Var = null;
                    je9 je9Var2 = null;
                    switch (i2) {
                        case 0:
                            if (i3 == ie9Var.h) {
                                ie9Var.h = 0;
                                if (oe9Var.E == ie9Var) {
                                    oe9Var.q();
                                }
                            }
                            if (((le9) sparseArray.get(i3)) != null) {
                                sparseArray.remove(i3);
                                le9.a(null, null);
                                return;
                            }
                            return;
                        case 1:
                            return;
                        case 2:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle = (Bundle) obj;
                                if (ie9Var.f == 0 && i3 == ie9Var.h && i4 >= 1) {
                                    ie9Var.h = 0;
                                    ie9Var.f = i4;
                                    xq4 a = xq4.a(bundle);
                                    if (oe9Var.E == ie9Var) {
                                        oe9Var.g(a);
                                    }
                                    if (oe9Var.E == ie9Var) {
                                        oe9Var.F = true;
                                        int size = arrayList.size();
                                        while (i5 < size) {
                                            ((je9) arrayList.get(i5)).b(oe9Var.E);
                                            i5++;
                                        }
                                        cz6 cz6Var = (cz6) oe9Var.h;
                                        if (cz6Var != null) {
                                            ie9 ie9Var2 = oe9Var.E;
                                            int i6 = ie9Var2.d;
                                            ie9Var2.d = i6 + 1;
                                            ie9Var2.b(10, i6, 0, cz6Var.a, null);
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
                                le9 le9Var = (le9) sparseArray.get(i3);
                                if (le9Var != null) {
                                    sparseArray.remove(i3);
                                    le9Var.b(bundle2);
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
                                if (((le9) sparseArray.get(i3)) != null) {
                                    sparseArray.remove(i3);
                                    le9.a(str, bundle3);
                                    return;
                                }
                            }
                            break;
                        case 5:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle4 = (Bundle) obj;
                                if (ie9Var.f != 0) {
                                    xq4 a2 = xq4.a(bundle4);
                                    if (oe9Var.E == ie9Var) {
                                        oe9Var.g(a2);
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 6:
                            if (obj instanceof Bundle) {
                                Bundle bundle5 = (Bundle) obj;
                                le9 le9Var2 = (le9) sparseArray.get(i3);
                                if (bundle5.containsKey("routeId")) {
                                    sparseArray.remove(i3);
                                    le9Var2.b(bundle5);
                                    break;
                                } else {
                                    le9Var2.getClass();
                                    le9.a("DynamicGroupRouteController is created without valid route id.", bundle5);
                                    break;
                                }
                            } else {
                                Log.w("MediaRouteProviderProxy", "No further information on the dynamic group controller");
                                break;
                            }
                        case 7:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle6 = (Bundle) obj;
                                if (ie9Var.f != 0) {
                                    Bundle bundle7 = (Bundle) bundle6.getParcelable("groupRoute");
                                    if (bundle7 != null) {
                                        az6Var = new az6(bundle7);
                                    } else {
                                        az6Var = null;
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
                                            uz6Var = null;
                                        } else {
                                            Bundle bundle9 = bundle8.getBundle("mrDescriptor");
                                            if (bundle9 != null) {
                                                az6Var2 = new az6(bundle9);
                                            } else {
                                                az6Var2 = null;
                                            }
                                            uz6Var = new uz6(az6Var2, bundle8.getInt("selectionState", 1), bundle8.getBoolean("isUnselectable", false), bundle8.getBoolean("isGroupable", false), bundle8.getBoolean("isTransferable", false));
                                        }
                                        arrayList2.add(uz6Var);
                                    }
                                    if (oe9Var.E == ie9Var) {
                                        int size3 = arrayList.size();
                                        while (true) {
                                            if (i5 < size3) {
                                                Object obj3 = arrayList.get(i5);
                                                i5++;
                                                je9 je9Var3 = (je9) obj3;
                                                if (je9Var3.a() == i4) {
                                                    je9Var2 = je9Var3;
                                                }
                                            }
                                        }
                                        if (je9Var2 instanceof me9) {
                                            ((me9) je9Var2).l(az6Var, arrayList2);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 8:
                            if (oe9Var.E == ie9Var) {
                                int size4 = arrayList.size();
                                while (true) {
                                    if (i5 < size4) {
                                        Object obj4 = arrayList.get(i5);
                                        i5++;
                                        je9 je9Var4 = (je9) obj4;
                                        if (je9Var4.a() == i4) {
                                            je9Var = je9Var4;
                                        }
                                    }
                                }
                                h48 h48Var = oe9Var.G;
                                if (h48Var != null && (je9Var instanceof wz6)) {
                                    wz6 wz6Var = (wz6) je9Var;
                                    j35 j35Var = (j35) ((wg3) h48Var.b).c;
                                    if (j35Var.e == wz6Var) {
                                        j35Var.i(j35Var.c(), 2);
                                    }
                                }
                                arrayList.remove(je9Var);
                                je9Var.c();
                                oe9Var.r();
                                break;
                            }
                            break;
                    }
                    int i8 = oe9.H;
                    return;
                }
                return;
        }
    }

    public yc() {
    }
}
