package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class wl6 implements RequestDelegate {
    public final byte a;
    public final cm6 b;

    public wl6(cm6 cm6Var, byte b) {
        this.a = b;
        this.b = cm6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final cm6 cm6Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        d03 d03Var;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        cm6 cm6Var2 = cm6Var;
                        switch (b2) {
                            case 0:
                                zl6 zl6Var = cm6Var2.a;
                                HashMap hashMap = cm6Var2.J;
                                ArrayList arrayList = cm6Var2.H;
                                HashMap hashMap2 = cm6Var2.I;
                                if (tL_error2 == null) {
                                    arrayList.clear();
                                    hashMap2.clear();
                                    hashMap.clear();
                                    TLRPC.TL_help_countriesList tL_help_countriesList = (TLRPC.TL_help_countriesList) tLObject2;
                                    for (int i2 = 0; i2 < tL_help_countriesList.countries.size(); i2++) {
                                        TLRPC.TL_help_country tL_help_country = tL_help_countriesList.countries.get(i2);
                                        for (int i3 = 0; i3 < tL_help_country.country_codes.size(); i3++) {
                                            TLRPC.TL_help_countryCode tL_help_countryCode = tL_help_country.country_codes.get(i3);
                                            if (tL_help_countryCode != null) {
                                                ?? obj = new Object();
                                                String str = tL_help_country.name;
                                                obj.a = str;
                                                String str2 = tL_help_country.default_name;
                                                obj.b = str2;
                                                if (str == null && str2 != null) {
                                                    obj.a = str2;
                                                }
                                                obj.c = tL_help_countryCode.country_code;
                                                obj.d = tL_help_country.iso2;
                                                arrayList.add(obj);
                                                List list = (List) hashMap2.get(tL_help_countryCode.country_code);
                                                if (list == null) {
                                                    String str3 = tL_help_countryCode.country_code;
                                                    ArrayList arrayList2 = new ArrayList();
                                                    hashMap2.put(str3, arrayList2);
                                                    list = arrayList2;
                                                }
                                                list.add(obj);
                                                if (tL_help_countryCode.patterns.size() > 0) {
                                                    hashMap.put(tL_help_countryCode.country_code, tL_help_countryCode.patterns);
                                                }
                                            }
                                        }
                                    }
                                    dm6 dm6Var = cm6Var2.h0;
                                    if (dm6Var.G == 2) {
                                        i = ((e) dm6Var).currentAccount;
                                        String i4 = nd8.i(nic.h(i).d(), false);
                                        if (!TextUtils.isEmpty(i4)) {
                                            if (i4.length() > 4) {
                                                for (int i5 = 4; i5 >= 1; i5--) {
                                                    String substring = i4.substring(0, i5);
                                                    List list2 = (List) hashMap2.get(substring);
                                                    if (list2 == null) {
                                                        d03Var = null;
                                                    } else if (list2.size() > 1) {
                                                        String string = kh7.e1().getString("phone_code_last_matched_".concat(substring), null);
                                                        Object n = cq1.n(1, list2);
                                                        if (string != null) {
                                                            d03Var = (d03) n;
                                                            int size = arrayList.size();
                                                            int i6 = 0;
                                                            while (true) {
                                                                if (i6 < size) {
                                                                    Object obj2 = arrayList.get(i6);
                                                                    i6++;
                                                                    d03 d03Var2 = (d03) obj2;
                                                                    if (Objects.equals(d03Var2.d, string)) {
                                                                        d03Var = d03Var2;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            d03Var = (d03) n;
                                                        }
                                                    } else {
                                                        d03Var = (d03) list2.get(0);
                                                    }
                                                    if (d03Var != null) {
                                                        zl6Var.setText(substring);
                                                        return;
                                                    }
                                                }
                                                zl6Var.setText(i4.substring(0, 1));
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                cm6Var2.N = false;
                                dm6 dm6Var2 = cm6Var2.h0;
                                dm6Var2.K1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        rj.u0(dm6Var2.getParentActivity(), ag6.M0(2131743416, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle.putString("password", Utilities.f(serializedData.toByteArray()));
                                    dm6Var2.J1(6, true, bundle, false);
                                    return;
                                }
                                dm6Var2.z1(ag6.M0(2131745742, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
            default:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        d03 d03Var;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        cm6 cm6Var2 = cm6Var;
                        switch (b2) {
                            case 0:
                                zl6 zl6Var = cm6Var2.a;
                                HashMap hashMap = cm6Var2.J;
                                ArrayList arrayList = cm6Var2.H;
                                HashMap hashMap2 = cm6Var2.I;
                                if (tL_error2 == null) {
                                    arrayList.clear();
                                    hashMap2.clear();
                                    hashMap.clear();
                                    TLRPC.TL_help_countriesList tL_help_countriesList = (TLRPC.TL_help_countriesList) tLObject2;
                                    for (int i2 = 0; i2 < tL_help_countriesList.countries.size(); i2++) {
                                        TLRPC.TL_help_country tL_help_country = tL_help_countriesList.countries.get(i2);
                                        for (int i3 = 0; i3 < tL_help_country.country_codes.size(); i3++) {
                                            TLRPC.TL_help_countryCode tL_help_countryCode = tL_help_country.country_codes.get(i3);
                                            if (tL_help_countryCode != null) {
                                                ?? obj = new Object();
                                                String str = tL_help_country.name;
                                                obj.a = str;
                                                String str2 = tL_help_country.default_name;
                                                obj.b = str2;
                                                if (str == null && str2 != null) {
                                                    obj.a = str2;
                                                }
                                                obj.c = tL_help_countryCode.country_code;
                                                obj.d = tL_help_country.iso2;
                                                arrayList.add(obj);
                                                List list = (List) hashMap2.get(tL_help_countryCode.country_code);
                                                if (list == null) {
                                                    String str3 = tL_help_countryCode.country_code;
                                                    ArrayList arrayList2 = new ArrayList();
                                                    hashMap2.put(str3, arrayList2);
                                                    list = arrayList2;
                                                }
                                                list.add(obj);
                                                if (tL_help_countryCode.patterns.size() > 0) {
                                                    hashMap.put(tL_help_countryCode.country_code, tL_help_countryCode.patterns);
                                                }
                                            }
                                        }
                                    }
                                    dm6 dm6Var = cm6Var2.h0;
                                    if (dm6Var.G == 2) {
                                        i = ((e) dm6Var).currentAccount;
                                        String i4 = nd8.i(nic.h(i).d(), false);
                                        if (!TextUtils.isEmpty(i4)) {
                                            if (i4.length() > 4) {
                                                for (int i5 = 4; i5 >= 1; i5--) {
                                                    String substring = i4.substring(0, i5);
                                                    List list2 = (List) hashMap2.get(substring);
                                                    if (list2 == null) {
                                                        d03Var = null;
                                                    } else if (list2.size() > 1) {
                                                        String string = kh7.e1().getString("phone_code_last_matched_".concat(substring), null);
                                                        Object n = cq1.n(1, list2);
                                                        if (string != null) {
                                                            d03Var = (d03) n;
                                                            int size = arrayList.size();
                                                            int i6 = 0;
                                                            while (true) {
                                                                if (i6 < size) {
                                                                    Object obj2 = arrayList.get(i6);
                                                                    i6++;
                                                                    d03 d03Var2 = (d03) obj2;
                                                                    if (Objects.equals(d03Var2.d, string)) {
                                                                        d03Var = d03Var2;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            d03Var = (d03) n;
                                                        }
                                                    } else {
                                                        d03Var = (d03) list2.get(0);
                                                    }
                                                    if (d03Var != null) {
                                                        zl6Var.setText(substring);
                                                        return;
                                                    }
                                                }
                                                zl6Var.setText(i4.substring(0, 1));
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                cm6Var2.N = false;
                                dm6 dm6Var2 = cm6Var2.h0;
                                dm6Var2.K1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        rj.u0(dm6Var2.getParentActivity(), ag6.M0(2131743416, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle.putString("password", Utilities.f(serializedData.toByteArray()));
                                    dm6Var2.J1(6, true, bundle, false);
                                    return;
                                }
                                dm6Var2.z1(ag6.M0(2131745742, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
