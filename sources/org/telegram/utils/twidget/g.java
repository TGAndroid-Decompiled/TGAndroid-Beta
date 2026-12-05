package org.telegram.utils.twidget;
public final class g implements h8d, g8d {
    public final Object a;

    public g(Object obj) {
        this.a = obj;
    }

    @Override
    public final void a(byte[] bArr) {
        WidgetEngineBackend.k((WidgetEngineBackend) this.a, bArr);
    }

    @Override
    public final void mo22run() {
        WidgetEngineBackend.m((h8d) this.a);
    }
}
