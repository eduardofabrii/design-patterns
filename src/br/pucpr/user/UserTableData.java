package br.pucpr.user;

import br.pucpr.table.TableData;
import java.util.ArrayList;
import java.util.List;

public class UserTableData implements TableData {
  private static final String[] HEADERS = {
    String.format("%-5s", "ID"),
    String.format("%-20s", "NOME"),
    String.format("%-22s", "EMAIL"),
    String.format("%-14s", "CPF")
  };

  private final List<User> users;
  private final boolean maskCpf;

  public UserTableData(ArrayList<User> users, boolean maskCpf) {
    this.users = new ArrayList<>();
    if (users != null) {
      for (var user : users) {
        if (user != null) {
          this.users.add(user);
        }
      }
    }
    this.maskCpf = maskCpf;
  }

  @Override
  public int getColumnsQuantity() {
    return HEADERS.length;
  }

  @Override
  public int getRowsQuantity() {
    return users.size();
  }

  @Override
  public String getColumnName(int column) {
    return HEADERS[column];
  }

  @Override
  public String getValue(int row, int column) {
    var user = users.get(row);
    return switch (column) {
      case 0 -> String.valueOf(user.getId());
      case 1 -> formatName(user.getName());
      case 2 -> validateAndFormatEmail(user.getEmail());
      case 3 -> formatCpf(user.getCpf(), maskCpf);
      default -> throw new IllegalArgumentException("Coluna inválida: " + column);
    };
  }

  private static String formatCpf(String cpf, boolean mask) {
    if (cpf == null || cpf.length() != 11) {
      return "CPF INVÁLIDO";
    }
    if (mask) {
      return "***." + cpf.substring(3, 6) + "." + cpf.substring(6, 9) + "-**";
    }
    return cpf.substring(0, 3)
        + "."
        + cpf.substring(3, 6)
        + "."
        + cpf.substring(6, 9)
        + "-"
        + cpf.substring(9, 11);
  }

  private static String validateAndFormatEmail(String email) {
    return email == null || !email.contains("@") ? "INVÁLIDO" : email;
  }

  private static String formatName(String name) {
    if (name == null || name.isEmpty()) {
      return "NÃO INFORMADO";
    }
    if (name.length() > 20) {
      name = name.substring(0, 17) + "...";
    }
    return name;
  }
}
