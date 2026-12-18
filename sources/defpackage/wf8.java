package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class wf8 implements TextWatcher {
    public final byte a;
    public final lg8 b;

    public wf8(lg8 lg8Var, byte b) {
        this.a = b;
        this.b = lg8Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        int indexOf;
        byte b = this.a;
        lg8 lg8Var = this.b;
        switch (b) {
            case 0:
                if (!lg8Var.d1 && lg8Var.X0 != 0 && lg8Var.c0[0].length() == lg8Var.X0) {
                    lg8Var.P.callOnClick();
                    return;
                }
                return;
            default:
                ArrayList arrayList = lg8Var.Y0;
                HashMap hashMap = lg8Var.a1;
                if (!lg8Var.d1) {
                    lg8Var.d1 = true;
                    String i = om8.i(lg8Var.c0[1].getText().toString(), false);
                    lg8Var.c0[1].setText(i);
                    kr5 kr5Var = (kr5) lg8Var.c0[2];
                    if (i.length() == 0) {
                        kr5Var.setHintText((String) null);
                        kr5Var.setHint(on6.M0(2131746978, null));
                        lg8Var.c0[0].setText(on6.M0(2131752093, null));
                    } else {
                        int i2 = 4;
                        if (i.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring = i.substring(0, i2);
                                    if (((String) hashMap.get(substring)) != null) {
                                        lg8Var.c0[1].setText(substring);
                                        str = i.substring(i2) + lg8Var.c0[2].getText().toString();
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
                                str = i.substring(1) + lg8Var.c0[2].getText().toString();
                                EditTextBoldCursor editTextBoldCursor = lg8Var.c0[1];
                                i = i.substring(0, 1);
                                editTextBoldCursor.setText(i);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        String str2 = (String) hashMap.get(i);
                        if (str2 != null && (indexOf = arrayList.indexOf(str2)) != -1) {
                            lg8Var.c0[0].setText((CharSequence) arrayList.get(indexOf));
                            String str3 = (String) lg8Var.b1.get(i);
                            if (str3 != null) {
                                kr5Var.setHintText(str3.replace('X', (char) 8211));
                                kr5Var.setHint((CharSequence) null);
                            }
                        } else {
                            kr5Var.setHintText((String) null);
                            kr5Var.setHint(on6.M0(2131746978, null));
                            lg8Var.c0[0].setText(on6.M0(2131742278, null));
                        }
                        if (!z) {
                            EditTextBoldCursor editTextBoldCursor2 = lg8Var.c0[1];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                        }
                        if (str != null) {
                            kr5Var.requestFocus();
                            kr5Var.setText(str);
                            kr5Var.setSelection(kr5Var.length());
                        }
                    }
                    lg8Var.d1 = false;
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
