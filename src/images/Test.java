package images;
            search.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
                public void insertUpdate(javax.swing.event.DocumentEvent e) {
                    searchTableFromDB(search.getText());
                }

                public void removeUpdate(javax.swing.event.DocumentEvent e) {
                    searchTableFromDB(search.getText());
                }

                public void changedUpdate(javax.swing.event.DocumentEvent e) {
                    searchTableFromDB(search.getText());
                }
            });