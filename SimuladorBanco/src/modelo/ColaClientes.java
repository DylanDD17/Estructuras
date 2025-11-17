package modelo;

import java.util.LinkedList;
import java.util.Queue;

public class ColaClientes {
    private Queue<Cliente> cola;
    private TipoCola tipo;
    
    public ColaClientes(TipoCola tipo) {
        this.cola = new LinkedList<>();
        this.tipo = tipo;
    }
    
    // Agregar cliente a la cola (enqueue)
    public void agregarCliente(Cliente cliente) {
        cola.offer(cliente);
    }
    
    // Remover y retornar el primer cliente (dequeue)
    public Cliente atenderCliente() {
        return cola.poll();
    }
    
    // Verificar si la cola está vacía
    public boolean estaVacia() {
        return cola.isEmpty();
    }
    
    // Obtener el tamaño actual de la cola
    public int getTamano() {
        return cola.size();
    }
    
    // Ver el primer cliente sin removerlo (peek)
    public Cliente verProximo() {
        return cola.peek();
    }
    
    // Obtener el tipo de cola
    public TipoCola getTipo() {
        return tipo;
    }
    
    // Obtener todos los clientes en la cola (para visualización)
    public Queue<Cliente> getCola() {
        return new LinkedList<>(cola);
    }
    
    // Limpiar la cola
    public void limpiar() {
        cola.clear();
    }
}
