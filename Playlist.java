package ListaReproducion;


class Playlist {
    private Song head;
    
    public void addSong(String name, int duration) {
        Song newSong = new Song(name, duration);
        
        if (head == null) {
            head = newSong;
        } else {
            Song current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newSong;
        }
    }
    
    public void removeSong(String name) {
        if (head == null) return;
        
        if (head.name.equals(name)) {
            head = head.next;
            return;
        }
        
        Song current = head;
        while (current.next != null && !current.next.name.equals(name)) {
            current = current.next;
        }
        
        if (current.next != null) {
            current.next = current.next.next;
        }
    }
    
    public void printPlaylist() {
        System.out.println("Lista actual:");
        Song current = head;
        int position = 1;
        
        while (current != null) {
            System.out.println(position + ". " + current.name + " (" + current.duration + " s)");
            current = current.next;
            position++;
        }
    }
    
    public int getTotalDuration() {
        int total = 0;
        Song current = head;
        
        while (current != null) {
            total += current.duration;
            current = current.next;
        }
        
        return total;
    }
}