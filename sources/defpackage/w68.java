package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class w68 implements TextWatcher {
    public final byte a;
    public final k78 b;

    public w68(k78 k78Var, byte b) {
        this.a = b;
        this.b = k78Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        int indexOf;
        byte b = this.a;
        k78 k78Var = this.b;
        switch (b) {
            case 0:
                if (!k78Var.a1 && k78Var.U0 != 0 && k78Var.Z[0].length() == k78Var.U0) {
                    k78Var.M.callOnClick();
                    return;
                }
                return;
            default:
                ArrayList arrayList = k78Var.V0;
                HashMap hashMap = k78Var.X0;
                if (!k78Var.a1) {
                    k78Var.a1 = true;
                    String i = nd8.i(k78Var.Z[1].getText().toString(), false);
                    k78Var.Z[1].setText(i);
                    jk5 jk5Var = (jk5) k78Var.Z[2];
                    if (i.length() == 0) {
                        jk5Var.setHintText((String) null);
                        jk5Var.setHint(ag6.M0(2131747046, null));
                        k78Var.Z[0].setText(ag6.M0(2131752091, null));
                    } else {
                        int i2 = 4;
                        if (i.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring = i.substring(0, i2);
                                    if (((String) hashMap.get(substring)) != null) {
                                        k78Var.Z[1].setText(substring);
                                        str = i.substring(i2) + k78Var.Z[2].getText().toString();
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
                                str = i.substring(1) + k78Var.Z[2].getText().toString();
                                EditTextBoldCursor editTextBoldCursor = k78Var.Z[1];
                                i = i.substring(0, 1);
                                editTextBoldCursor.setText(i);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        String str2 = (String) hashMap.get(i);
                        if (str2 != null && (indexOf = arrayList.indexOf(str2)) != -1) {
                            k78Var.Z[0].setText((CharSequence) arrayList.get(indexOf));
                            String str3 = (String) k78Var.Y0.get(i);
                            if (str3 != null) {
                                jk5Var.setHintText(str3.replace('X', (char) 8211));
                                jk5Var.setHint((CharSequence) null);
                            }
                        } else {
                            jk5Var.setHintText((String) null);
                            jk5Var.setHint(ag6.M0(2131747046, null));
                            k78Var.Z[0].setText(ag6.M0(2131742358, null));
                        }
                        if (!z) {
                            EditTextBoldCursor editTextBoldCursor2 = k78Var.Z[1];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                        }
                        if (str != null) {
                            jk5Var.requestFocus();
                            jk5Var.setText(str);
                            jk5Var.setSelection(jk5Var.length());
                        }
                    }
                    k78Var.a1 = false;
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
