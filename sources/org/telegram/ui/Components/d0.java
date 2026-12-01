package org.telegram.ui.Components;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ThemeEditorView;
public final class d0 extends sb9 {
    public final Context c;
    public int d;
    public ArrayList e = new ArrayList();
    public ArrayList f = new ArrayList();
    public q79 h;
    public String n;
    public final ThemeEditorView.EditorAlert r;

    public d0(ThemeEditorView.EditorAlert editorAlert, Context context) {
        this.r = editorAlert;
        this.c = context;
    }

    public static CharSequence E(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String trim = str.trim();
        String lowerCase = trim.toLowerCase();
        int i = 0;
        while (true) {
            int indexOf = lowerCase.indexOf(str2, i);
            if (indexOf == -1) {
                break;
            }
            int length = str2.length() + indexOf;
            if (i != 0) {
                if (i != indexOf + 1) {
                    spannableStringBuilder.append((CharSequence) trim.substring(i, indexOf));
                }
            } else if (indexOf != 0) {
                spannableStringBuilder.append((CharSequence) trim.substring(0, indexOf));
            }
            String substring = trim.substring(indexOf, Math.min(trim.length(), length));
            if (substring.startsWith(" ")) {
                spannableStringBuilder.append((CharSequence) " ");
            }
            String trim2 = substring.trim();
            int length2 = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) trim2);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-11697229), length2, trim2.length() + length2, 33);
            i = length;
        }
        if (i != -1 && i < trim.length()) {
            spannableStringBuilder.append((CharSequence) trim.substring(i));
        }
        return spannableStringBuilder;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        return true;
    }

    @Override
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        int c;
        if (yc9Var.f == 0) {
            boolean z = true;
            int i2 = i - 1;
            cub cubVar = (cub) ((ArrayList) this.e.get(i2)).get(0);
            if (cubVar.e == ctb.Ee) {
                c = 0;
            } else {
                c = cubVar.c();
            }
            cqb cqbVar = (cqb) yc9Var.a;
            cqbVar.a.setText((CharSequence) this.f.get(i2));
            cqbVar.b = c;
            if (c != 0) {
                z = false;
            }
            cqbVar.setWillNotDraw(z);
            cqbVar.invalidate();
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        View cqbVar;
        Context context = this.c;
        if (i != 0) {
            cqbVar = new View(context);
            cqbVar.setLayoutParams(new kc9(-1, gl.M(56.0f)));
        } else {
            cqbVar = new cqb(context);
            cqbVar.setLayoutParams(new kc9(-1, -2));
        }
        return new yc9(cqbVar);
    }
}
