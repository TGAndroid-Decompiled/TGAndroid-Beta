package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class y78 implements TextWatcher {
    public final byte a;
    public final m88 b;

    public y78(m88 m88Var, byte b) {
        this.a = b;
        this.b = m88Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        int indexOf;
        byte b = this.a;
        m88 m88Var = this.b;
        switch (b) {
            case 0:
                if (!m88Var.a1 && m88Var.U0 != 0 && m88Var.Z[0].length() == m88Var.U0) {
                    m88Var.M.callOnClick();
                    return;
                }
                return;
            default:
                ArrayList arrayList = m88Var.V0;
                HashMap hashMap = m88Var.X0;
                if (!m88Var.a1) {
                    m88Var.a1 = true;
                    String i = qe8.i(m88Var.Z[1].getText().toString(), false);
                    m88Var.Z[1].setText(i);
                    sl5 sl5Var = (sl5) m88Var.Z[2];
                    if (i.length() == 0) {
                        sl5Var.setHintText((String) null);
                        sl5Var.setHint(jh6.M0(2131747030, null));
                        m88Var.Z[0].setText(jh6.M0(2131752093, null));
                    } else {
                        int i2 = 4;
                        if (i.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring = i.substring(0, i2);
                                    if (((String) hashMap.get(substring)) != null) {
                                        m88Var.Z[1].setText(substring);
                                        str = i.substring(i2) + m88Var.Z[2].getText().toString();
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
                                str = i.substring(1) + m88Var.Z[2].getText().toString();
                                EditTextBoldCursor editTextBoldCursor = m88Var.Z[1];
                                i = i.substring(0, 1);
                                editTextBoldCursor.setText(i);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        String str2 = (String) hashMap.get(i);
                        if (str2 != null && (indexOf = arrayList.indexOf(str2)) != -1) {
                            m88Var.Z[0].setText((CharSequence) arrayList.get(indexOf));
                            String str3 = (String) m88Var.Y0.get(i);
                            if (str3 != null) {
                                sl5Var.setHintText(str3.replace('X', (char) 8211));
                                sl5Var.setHint((CharSequence) null);
                            }
                        } else {
                            sl5Var.setHintText((String) null);
                            sl5Var.setHint(jh6.M0(2131747030, null));
                            m88Var.Z[0].setText(jh6.M0(2131742336, null));
                        }
                        if (!z) {
                            EditTextBoldCursor editTextBoldCursor2 = m88Var.Z[1];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                        }
                        if (str != null) {
                            sl5Var.requestFocus();
                            sl5Var.setText(str);
                            sl5Var.setSelection(sl5Var.length());
                        }
                    }
                    m88Var.a1 = false;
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
