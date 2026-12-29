package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class za8 implements TextWatcher {
    public final byte a;
    public final mb8 b;

    public za8(mb8 mb8Var, byte b) {
        this.a = b;
        this.b = mb8Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        int indexOf;
        byte b = this.a;
        mb8 mb8Var = this.b;
        switch (b) {
            case 0:
                if (!mb8Var.d1 && mb8Var.X0 != 0 && mb8Var.c0[0].length() == mb8Var.X0) {
                    mb8Var.P.callOnClick();
                    return;
                }
                return;
            default:
                ArrayList arrayList = mb8Var.Y0;
                HashMap hashMap = mb8Var.a1;
                if (!mb8Var.d1) {
                    mb8Var.d1 = true;
                    String i = kh8.i(mb8Var.c0[1].getText().toString(), false);
                    mb8Var.c0[1].setText(i);
                    vm5 vm5Var = (vm5) mb8Var.c0[2];
                    if (i.length() == 0) {
                        vm5Var.setHintText((String) null);
                        vm5Var.setHint(fj6.M0(2131746904, null));
                        mb8Var.c0[0].setText(fj6.M0(2131752057, null));
                    } else {
                        int i2 = 4;
                        if (i.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring = i.substring(0, i2);
                                    if (((String) hashMap.get(substring)) != null) {
                                        mb8Var.c0[1].setText(substring);
                                        str = i.substring(i2) + mb8Var.c0[2].getText().toString();
                                        i = substring;
                                        z = true;
                                    } else {
                                        i2--;
                                    }
                                } else {
                                    z = false;
                                    str = null;
                                }
                            }
                            if (!z) {
                                str = i.substring(1) + mb8Var.c0[2].getText().toString();
                                EditTextBoldCursor editTextBoldCursor = mb8Var.c0[1];
                                i = i.substring(0, 1);
                                editTextBoldCursor.setText(i);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        String str2 = (String) hashMap.get(i);
                        if (str2 != null && (indexOf = arrayList.indexOf(str2)) != -1) {
                            mb8Var.c0[0].setText((CharSequence) arrayList.get(indexOf));
                            String str3 = (String) mb8Var.b1.get(i);
                            if (str3 != null) {
                                vm5Var.setHintText(str3.replace('X', (char) 8211));
                                vm5Var.setHint((CharSequence) null);
                            }
                        } else {
                            vm5Var.setHintText((String) null);
                            vm5Var.setHint(fj6.M0(2131746904, null));
                            mb8Var.c0[0].setText(fj6.M0(2131742170, null));
                        }
                        if (!z) {
                            EditTextBoldCursor editTextBoldCursor2 = mb8Var.c0[1];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                        }
                        if (str != null) {
                            vm5Var.requestFocus();
                            vm5Var.setText(str);
                            vm5Var.setSelection(vm5Var.length());
                        }
                    }
                    mb8Var.d1 = false;
                    return;
                }
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }
}
